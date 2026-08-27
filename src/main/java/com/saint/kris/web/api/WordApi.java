package com.saint.kris.web.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dto.IdentifierDto;
import com.saint.kris.dto.TextDto;
import com.saint.kris.model.NumberSystem;
import com.saint.kris.model.WordMetadata;
import com.saint.kris.model.WordModel;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.request.WordRequest;
import com.saint.kris.web.response.ApiResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Getter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.springframework.data.web.PagedModel;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.*;

@Tag(
        name = "Word",
        description = "Operations for managing words"
)
@Getter
public abstract class WordApi<W,T,C,P,S> extends BaseApi {

    public WordApi(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }

    @Tag(name = "word", description = "add new word or example")
    @Operation(summary = "add",
            description = "add new word or example")

    @ApiResponses({
            @ApiResponse(responseCode = "201", content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ApiResult.class))})})

    @Schema
    public  abstract ResponseEntity<ApiResult<Collection<IdentifierDto>>> add(DocumentRequest request);


    @Tag(name = "word", description = "word")
    @Operation(summary = "fetch",
            description = "fetch word by it's sku identifier")

    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ApiResult.class))})})
   public abstract ResponseEntity<ApiResult<W>> fetch(
            UUID identifier
    );


   public abstract ResponseEntity<ApiResult<PagedModel<W>>> fetchAll(
            Integer page,
            Integer size,
           Set<String> scripts, Set<String> identifiers,Set<Integer> rows

    );

    public abstract   ResponseEntity<ApiResult<T>> fetchText(UUID sku);

    public abstract   ResponseEntity<ApiResult<T>> fetchTextNyRow(Integer row);

    public abstract ResponseEntity<ApiResult<Collection<T>>> fetchTexts(Collection<UUID> identifiers, Set<UUID> scripts);

    public abstract ResponseEntity<ApiResult<Collection<T>>> fetchTextsByRows(Collection<Integer> rows, Set<UUID> scripts);


    public abstract ResponseEntity<ApiResult<C>> fetchContent(UUID sku);

    public abstract ResponseEntity<ApiResult<C>> fetchContentByRow(Integer row);

    public abstract ResponseEntity<ApiResult<Collection<IdentifierDto>>> addContents(DocumentRequest request);

    public abstract ResponseEntity<ApiResult<Collection<C>>> fetchContents(Collection<UUID> skus,Set<UUID> Script, Set<UUID> languages);

    public abstract ResponseEntity<ApiResult<Collection<C>>> fetchContentsByRow(Collection<Integer> rows,Set<UUID> Script, Set<UUID> languages);

    public abstract ResponseEntity<ApiResult<P>> fetchPayload(UUID sku);


    public abstract ResponseEntity<ApiResult<Collection<IdentifierDto>>> addType(DocumentRequest request);

    public abstract ResponseEntity<ApiResult<P>> fetchPayloadByRow(Integer row);

    public abstract ResponseEntity<ApiResult<Collection<P>>> fetchPayloads(Collection<UUID> skus, Set<UUID> scripts,
                                                                           Set<UUID> languages, Set<UUID> dialects);

    public abstract ResponseEntity<ApiResult<Collection<W>>> update(DocumentRequest request);

    public abstract ResponseEntity<ApiResult<Collection<IdentifierDto>>> addImage(@Parameter DocumentRequest request);

    public abstract ResponseEntity<ApiResult<Collection<IdentifierDto>>> audio(@Parameter DocumentRequest request);


    public abstract ResponseEntity<ApiResult<S>> fetchTrait(UUID sku);

    public abstract ResponseEntity<ApiResult<S>> fetchTraitByRow(Integer row);
    public abstract ResponseEntity<ApiResult<Collection<S>>> fetchTraits(List<UUID> identifiers, List<UUID> dialects);
    public abstract ResponseEntity<ApiResult<Collection<S>>> fetchTraitsByRows(List<Integer> rows, List<UUID> dialects);

    public Collection<WordModel> getModels(DocumentRequest request){
       Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());
       Collection<WordModel> results = new ArrayList<>();
       WordRequest word = request.getSheet();
       Map<String,Integer> conversion = null;
       NumberSystem system = null;
       if(!ObjectUtils.isEmpty(request.getConverter())){
           conversion = getNumericalConverter().convert(request.getConverter());
           system = request.getConverter().getNumberSystem();
       }
       for(Row row : sheet){
           if(!isRowEmpty(row)){
               Integer rowNum = ObjectUtils.isEmpty(word.getRow())? null: getNumeric(row, word.getRow(),conversion,system);
               Integer ordinal = ObjectUtils.isEmpty(word.getOrdinal())?null: getNumeric(row, word.getOrdinal(),conversion,system);
               Integer script = ObjectUtils.isEmpty(word.getScript())?null: getNumeric(row, word.getScript(),conversion,system);
               Integer wordOrdinal = ObjectUtils.isEmpty(word.getWord()) ? null: getNumeric(row, word.getWord(),conversion,system);
              // Integer definition = ObjectUtils.isEmpty(word.getDefinition()) ? null: getNumeric(row, word.getDefinition(),conversion,system);
               Integer language = ObjectUtils.isEmpty(word.getLanguage()) ? null: getNumeric(row, word.getLanguage(),conversion,system);

              // Integer example = ObjectUtils.isEmpty(word.getExample()) ? null: getNumeric(row, word.getExample(),conversion,system);

               Integer dialect = ObjectUtils.isEmpty(word.getDialect()) ? null: getNumeric(row, word.getDialect(),conversion,system);
               String text =  ObjectUtils.isEmpty(word.getText())? null: getText(row, word.getText());


               WordMetadata meta = WordMetadata.builder()
                       .row(rowNum)
                       .ordinal(ordinal)
                       .script(script)
                       .text(text)
                       .dialect(dialect)
                       .language(language)
                       //.example(example)
                      // .definition(definition)
                       .word(wordOrdinal)
                       .build();

               WordModel model = WordModel.builder()
                       .word(meta)
                       .build();

               results.add(model);
           }
       }
       return results;
   }

    public Collection<WordModel> getReferenceModels(@RequestBody DocumentRequest request){
        Sheet referenceSheet = getByName(request.getReference().getName(), request.getScript(), request.getVersion());
        Collection<WordModel> results = new ArrayList<>();
        WordRequest reference = request.getReference();
        Map<String,Integer> conversion = null;
        NumberSystem system = null;
        if(!ObjectUtils.isEmpty(request.getConverter())){
            conversion = getNumericalConverter().convert(request.getConverter());
            system = request.getConverter().getNumberSystem();
        }
        for(Row row : referenceSheet){
            if(!isRowEmpty(row)){
                Integer rowNum = getNumeric(row, reference.getRow(),conversion,system);
                Integer ordinal = ObjectUtils.isEmpty(reference.getOrdinal())?null: getNumeric(row, reference.getOrdinal(),conversion,system);
                Integer dialect =  ObjectUtils.isEmpty(reference.getDialect())? null: getNumeric(row, reference.getDialect(),conversion,system);
                Integer language =  ObjectUtils.isEmpty(reference.getLanguage()) ? null: getNumeric(row, reference.getLanguage(),conversion,system);
                Integer definition =  ObjectUtils.isEmpty(reference.getDefinition()) ? null: getNumeric(row, reference.getDefinition(),conversion,system);
                Integer example =  ObjectUtils.isEmpty(reference.getExample()) ? null: getNumeric(row, reference.getExample(),conversion,system);

                WordMetadata meta = WordMetadata.builder()
                        .row(rowNum)
                        .ordinal(ordinal)
                        .language(language)
                        .dialect(dialect)
                        .definition(definition)
                        .example(example)
                        .build();

                Collection<WordMetadata> wordRows = getRow(rowNum,ordinal,request,conversion,system);

                for(WordMetadata wordMetaData: wordRows){

                    WordModel model = WordModel.builder()
                            .reference(meta)
                            .word(wordMetaData)
                            .build();

                    results.add(model);
                }

            }
        }
        return results;
    }

    public Collection<WordMetadata> getRow(Integer refRow, Integer refOrdinal, DocumentRequest request,
                                  Map<String, Integer> conversion, NumberSystem system){

        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());
        WordRequest word = request.getSheet();
        Collection<WordMetadata> results = new ArrayList<>();

        for(Row row : sheet){
            if(!isRowEmpty(row)){
                Integer rowNum = getNumeric(row, word.getRow(),conversion,system);
                Integer ordinal = getNumeric(row, word.getOrdinal(),conversion,system);
                if(rowNum.equals(refRow) && ordinal.equals(refOrdinal)){

                    Integer script =  ObjectUtils.isEmpty(word.getScript()) ? null
                            : getNumeric(row, word.getScript(),conversion,system);

                    Integer langauge =  ObjectUtils.isEmpty(word.getLanguage()) ? null
                            : getNumeric(row, word.getLanguage(),conversion,system);

                    Integer dialect =  ObjectUtils.isEmpty(word.getDialect()) ? null
                            : getNumeric(row, word.getDialect(),conversion,system);

                    String text =  ObjectUtils.isEmpty(word.getText()) ? null: getText(row, word.getText());



                    WordMetadata meta = WordMetadata.builder()
                            .row(rowNum)
                            .ordinal(ordinal)
                            .script(script)
                            .language(langauge)
                            .dialect(dialect)
                            .text(text)
                            .build();

                    results.add(meta);
                }
            }
        }
        return results;
    }
}
