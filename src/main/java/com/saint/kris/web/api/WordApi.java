package com.saint.kris.web.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dto.ContentDto;
import com.saint.kris.dto.IdentifierDto;
import com.saint.kris.dto.PayloadDto;
import com.saint.kris.dto.TextDto;
import com.saint.kris.model.NumberSystem;
import com.saint.kris.model.WordModel;
import com.saint.kris.web.request.ColumRequest;
import com.saint.kris.web.request.DocumentRequest;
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
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.*;

@Getter
public abstract class WordApi<W,T,C,P,D> extends BaseApi {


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
    @Tag(name = "example", description = "example")
    @Operation(summary = "fetch",
            description = "fetch word or example by it's sku identifier")

    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ApiResult.class))})})
   public abstract ResponseEntity<ApiResult<W>> fetch(
            UUID identifier
    );


   public abstract ResponseEntity<ApiResult<PagedModel<W>>> fetchAll(
            Integer page,
            Integer size,
           List<String> scripts
    );

  public abstract   ResponseEntity<ApiResult<T>> fetchText(UUID sku);

    public abstract ResponseEntity<ApiResult<Collection<TextDto>>> fetchTexts(Collection<UUID> identifiers, Set<UUID> scripts);

    public abstract ResponseEntity<ApiResult<C>> fetchContent(UUID sku);

    public abstract ResponseEntity<ApiResult<Collection<ContentDto>>> fetchContents(Collection<UUID> skus,Set<UUID> Script, Set<UUID> languages);

    public abstract ResponseEntity<ApiResult<P>> fetchPayload(UUID sku);

    public abstract ResponseEntity<ApiResult<Collection<P>>> fetchPayloads(Collection<UUID> skus, Set<UUID> scripts,
                                                                           Set<UUID> languages, Set<UUID> dialects);

    public abstract ResponseEntity<ApiResult<Collection<W>>> update(DocumentRequest request);

    public abstract ResponseEntity<ApiResult<Collection<W>>> addImage(@Parameter DocumentRequest request);

    public abstract ResponseEntity<ApiResult<Collection<P>>> addSound(@Parameter DocumentRequest request);

   public Collection<WordModel> getModels(DocumentRequest request){
       Sheet reference = getByName(request.getReference().getName(), request.getScript(), request.getVersion());
       Collection<WordModel> results = new ArrayList<>();
       ColumRequest refColumns = request.getReference();
       ColumRequest sheetColumns = request.getSheet();
       Map<String,Integer> conversion = null;
       NumberSystem system = null;
       if(!ObjectUtils.isEmpty(request.getConverter())){
           conversion = getNumericalConverter().convert(request.getConverter());
           system = request.getConverter().getNumberSystem();
       }
       for(Row row : reference){
           if(!isRowEmpty(row)){
               Integer rowNum = getNumeric(row, refColumns.getWord().getRow(),conversion,system);
               Integer refOrdinal = getNumeric(row, refColumns.getWord().getOrdinal(),conversion,system);
               Integer script = getNumeric(row, refColumns.getScript().getOrdinal(),conversion,system);
               Integer dialect = getNumeric(row, refColumns.getDialect().getOrdinal(),conversion,system);
               Integer language = getNumeric(row, refColumns.getLanguage().getOrdinal(),conversion,system);

               boolean byRow = !ObjectUtils.isEmpty(refColumns.getWord().getFilters().getRow()) && refColumns.getWord().getFilters().getRow();

               Collection<Row> sheetRow;
               if(byRow){
                   sheetRow = getRow(byRow,rowNum,request,conversion,system);
               }else{
                   sheetRow = getRow(byRow,refOrdinal,request,conversion,system);
               }

               for(Row sr: sheetRow){
                   Integer ordinal  = getNumeric(sr, sheetColumns.getWord().getOrdinal(),conversion,system);
                   String text =  getText(sr, sheetColumns.getWord().getText());

                   WordModel model = WordModel.builder()
                           .row(rowNum)
                           .ordinal(ordinal)
                           .script(script)
                           .language(language)
                           .dialect(dialect)
                           .text(text)
                           .build();
                   results.add(model);
               }
           }
       }
       return results;
   }

    public Collection<WordModel> getModelsReferences(@RequestBody DocumentRequest request){
        Sheet sheet = getByName(request.getReference().getName(), request.getScript(), request.getVersion());
        Collection<WordModel> results = new ArrayList<>();
        ColumRequest columns = request.getReference();
        Map<String,Integer> conversion = null;
        NumberSystem system = null;
        if(!ObjectUtils.isEmpty(request.getConverter())){
            conversion = getNumericalConverter().convert(request.getConverter());
            system = request.getConverter().getNumberSystem();
        }
        for(Row row : sheet){
            if(!isRowEmpty(row)){
                Integer rowNum = getNumeric(row, columns.getWord().getRow(),conversion,system);
                Integer ordinal = getNumeric(row, columns.getWord().getOrdinal(),conversion,system);
                boolean byRow = !ObjectUtils.isEmpty(columns.getWord().getFilters().getRow()) && columns.getWord().getFilters().getRow();

                Collection<Row> sheetRow;
                if(byRow){
                    sheetRow = getRow(byRow,rowNum,request,conversion,system);
                }else{
                   sheetRow = getRow(byRow,ordinal,request,conversion,system);
                }

                for(Row sr: sheetRow){
                    Integer script = getNumeric(sr,request.getSheet().getScript().getOrdinal(),conversion,system);
                    String text = getText(sr,request.getSheet().getWord().getText());

                    WordModel model = WordModel.builder()
                            .row(rowNum)
                            .ordinal(ordinal)
                            .script(script)
                            .text(text)
                            .build();
                    results.add(model);
                }
            }
        }
        return results;
    }

    public Collection<Row> getRow(boolean byRow, Integer ref, DocumentRequest request, Map<String, Integer> conversion, NumberSystem system){
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());
        ColumRequest columns = request.getSheet();
        Collection<Row> results = new ArrayList<>();

        for(Row row : sheet){
            if(!isRowEmpty(row)){
                Integer sheetRow = getNumeric(row, columns.getWord().getRow(),conversion,system);
                Integer sheetOrdinal = getNumeric(row, columns.getWord().getOrdinal(),conversion,system);
                if(byRow && sheetRow.equals(ref)){
                    results.add(row);
                }else if(sheetOrdinal.equals(ref)){
                    results.add(row);
                }
            }
        }
        return results;
    }
}
