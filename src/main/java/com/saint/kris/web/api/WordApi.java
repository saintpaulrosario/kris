package com.saint.kris.web.api;

import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Definition;
import com.saint.kris.entity.Word;
import com.saint.kris.model.NumberSystem;
import com.saint.kris.model.Types;
import com.saint.kris.model.WordModel;
import com.saint.kris.web.request.ColumRequest;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.IdentifierResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;

import java.util.*;

@Getter
@RequiredArgsConstructor
public abstract class WordApi<T, O> extends BaseLoader {
    private final NumericalConverter numericalConverter;
    private final ModelMapper modelMapper;

    @Tag(name = "word", description = "add new word or example")
    @Operation(summary = "add",
            description = "add new word or example")

    @ApiResponses({
            @ApiResponse(responseCode = "201", content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ApiResult.class))})})

    @Schema
    public  abstract ResponseEntity<ApiResult<Collection<IdentifierResponse>>> add(DocumentRequest request);


    @Tag(name = "word", description = "word")
    @Tag(name = "example", description = "example")
    @Operation(summary = "fetch",
            description = "fetch word or example by it's sku identifier")

    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ApiResult.class))})})
   public abstract ResponseEntity<ApiResult<O>> fetch(
            UUID identifier
    );

   public abstract ResponseEntity<ApiResult<Collection<List<O>>>> addImage(@Parameter DocumentRequest request);

   public abstract ResponseEntity<ApiResult<Page<O>>> fetchAll(
            Integer page,
            Integer size,
            Types maya
    );

   public Collection<WordModel> getModels(DocumentRequest request){
       Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());
       Sheet reference = getByName(request.getReference().getName(), request.getScript(), request.getVersion());
       Collection<WordModel> results = new ArrayList<>();
       ColumRequest refCols = request.getReference();
       ColumRequest sheetCols = request.getSheet();
       Map<String,Integer> conversion = null;
       NumberSystem system = null;
       if(!ObjectUtils.isEmpty(request.getConverter())){
           conversion = numericalConverter.convert(request.getConverter());
           system = request.getConverter().getNumberSystem();
       }
       for(Row refRow : reference){
           if(!isRowEmpty(refRow)){
               Integer row = getNumeric(refRow, refCols.getWord().getRow(),conversion,system);
               Integer ordinal = getNumeric(refRow, refCols.getWord().getOrdinal(),conversion,system);
               Integer language = getNumeric(refRow, refCols.getLanguage().getOrdinal(),conversion,system);
               Integer dialect = getNumeric(refRow, refCols.getDialect().getOrdinal(),conversion,system);
               Integer rank = getNumeric(refRow, refCols.getWord().getRank(),conversion,system);


               Row sheetRow = fetchRow(row,sheet,sheetCols,conversion,system);
               Integer script = getNumeric(sheetRow, sheetCols.getScript().getOrdinal(),conversion,system);
               //Integer root = getOptionalNumeric(sheetRow,sheetCols.getWord().getRoot(),conversion,system);
               String text;
               if(!ObjectUtils.isEmpty(refCols) && !ObjectUtils.isEmpty(refCols.getWord())
                       && !ObjectUtils.isEmpty(refCols.getWord().getText())){
                   text = getText(refRow, refCols.getWord().getText());
               }else{
                  text = getText(sheetRow, sheetCols.getWord().getText());
               }

               WordModel model = WordModel.builder()
                       .row(row)
                       .ordinal(ordinal)
                       .language(language)
                       .dialect(dialect)
                       .script(script)
                       .rank(rank)
                       .text(text)
                       .build();
               results.add(model);
           }
       }
       return results;
   }


    public ApiResult<Collection<IdentifierResponse>> getApiResult(Collection<Word> words) {
        Collection<IdentifierResponse> payload =  modelMapper.map(
                words,
                new TypeToken<Collection<IdentifierResponse>>() {}.getType()
        );

        return ApiResult.<Collection<IdentifierResponse>>builder()
                .success(true)
                .payload(payload)
                .build();
    }

}
