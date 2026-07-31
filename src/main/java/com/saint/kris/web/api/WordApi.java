package com.saint.kris.web.api;

import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dto.IdentifierDto;
import com.saint.kris.dto.WordContentDto;
import com.saint.kris.dto.WordDto;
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
import org.springframework.data.web.PagedModel;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.*;

@Getter
public abstract class WordApi<W,T,C,P,D> extends BaseApi {


    public WordApi(NumericalConverter numericalConverter, ModelMapper modelMapper) {
        super(numericalConverter, modelMapper);
    }

    @Tag(name = "word", description = "add new word or example")
    @Operation(summary = "add",
            description = "add new word or example")

    @ApiResponses({
            @ApiResponse(responseCode = "201", content = {@Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ApiResult.class))})})

    @Schema
    public  abstract ResponseEntity<ApiResult<Collection<W>>> add(DocumentRequest request);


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

   public abstract ResponseEntity<ApiResult<Collection<W>>> addImage(@Parameter DocumentRequest request);

   public abstract ResponseEntity<ApiResult<PagedModel<W>>> fetchAll(
            Integer page,
            Integer size,
            Types maya
    );

  public abstract   ResponseEntity<ApiResult<T>> fetchText(@PathVariable UUID sku);

    public abstract ResponseEntity<ApiResult<C>> fetchContent(UUID sku);

    public abstract ResponseEntity<ApiResult<P>> fetchPayload(UUID sku);

   public Collection<WordModel> getModels(DocumentRequest request){
       Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());
       Collection<WordModel> results = new ArrayList<>();
       ColumRequest columns = request.getSheet();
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
               Integer script = getNumeric(row, columns.getScript().getOrdinal(),conversion,system);
               String text =  getText(row, columns.getWord().getText());

               WordModel model = WordModel.builder()
                       .row(rowNum)
                       .ordinal(ordinal)
                       .script(script)
                       .text(text)
                       .build();
               results.add(model);
           }
       }
       return results;
   }



    public String getWordUrl(UUID sku){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/word/{sku}")
                .buildAndExpand(sku)
                .toUriString();
    }


    public String getTextUrl(UUID sku){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/word/text/{sku}")
                .buildAndExpand(sku)
                .toUriString();
    }

    public String getContentUrl(UUID sku){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/word/content/{sku}")
                .buildAndExpand(sku)
                .toUriString();
    }

    public String getPayloadUrl(UUID sku){
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/word//payload/{sku}")
                .buildAndExpand(sku)
                .toUriString();
    }

    public String getScriptUrl(UUID uuid){
        return ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/script/{sku}")
                .buildAndExpand(uuid)
                .toUriString();
    }

}
