package com.saint.kris.web.controller;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.ExampleDao;
import com.saint.kris.entity.Example;
import com.saint.kris.exception.AppException;
import com.saint.kris.model.Types;
import com.saint.kris.service.ExampleService;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.request.ColumRequest;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.request.KeyValuePair;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("example")
@RequiredArgsConstructor
@Slf4j
public class ExampleController extends BaseLoader {
    private final ExampleService exampleService;
    private final ModelMapper modelMapper;

    @PostMapping
    public ResponseEntity<ApiResult<Collection<ExampleDao>>> add(@RequestBody @Valid DocumentRequest request) {
        Sheet refSheet = getByName(request.getRefSheet().getName(), request.getLanguage(), request.getVersion());
        Sheet sheet = getByName(request.getSheet().getName(), request.getLanguage(), request.getVersion());

        Collection<Example> results = new ArrayList<>();
        ColumRequest refColumns = request.getRefSheet().getColumns();
        ColumRequest sheetColumns = request.getSheet().getColumns();

        for(Row row: refSheet){
            if(!isRowEmpty(row)){
                int refOrdinal = getNumeric(row, refColumns.getExample().getOrdinal());
                int refRank = getNumeric(row, refColumns.getExample().getRank());
                int wordRank = getNumeric(row, refColumns.getWord().getRank());
                int wordOrdinal = getNumeric(row, refColumns.getWord().getOrdinal());
                int script = getNumeric(row,refColumns.getScript().getOrdinal());
                int dialect = getNumeric(row, refColumns.getDialect().getOrdinal());
                int language = getNumeric(row, refColumns.getLanguage().getOrdinal());
                int rowNum = getNumeric(row, sheetColumns.getExample().getRow());

                KeyValuePair exampleKey = KeyValuePair.builder()
                        .ordinal(refOrdinal)
                        .rank(refRank)
                        .row(rowNum)
                        .build();

                KeyValuePair wordKey = KeyValuePair.builder()
                        .ordinal(wordOrdinal)
                        .rank(wordRank)
                        .build();

                KeyValuePair languageKey = KeyValuePair.builder()
                        .ordinal(language)
                        .build();

                KeyValuePair dialectKey = KeyValuePair.builder()
                        .ordinal(dialect)
                        .build();

                KeyValuePair scriptKey = KeyValuePair.builder()
                        .ordinal(script)
                        .build();

                ColumRequest columRequest = ColumRequest.builder()
                        .example(exampleKey)
                        .word(wordKey)
                        .language(languageKey)
                        .dialect(dialectKey)
                        .script(scriptKey)
                        .build();

                //todo valid with words
                ColumRequest cols = fetchRow(row,sheet,columRequest,request);
                if(isValidWord(cols,request)){
                    String examplePayload = cols.getExample().getPayload();
                    int exampleOrdinal = cols.getExample().getOrdinal();


                    log.info("adding example row: {} ordinal: {}, payload: {} script: {}, language {} , dialect: {} for word: {} with rank: {}",
                            row,exampleOrdinal,examplePayload, script, language, dialect, wordOrdinal, wordRank);

                    Example example = exampleService.add(rowNum, exampleOrdinal, script, language, dialect, refRank, examplePayload, null,
                            wordOrdinal, wordRank, Types.EXAMPLE);

                    results.add(example);

                }
            }
            }
        Collection<ExampleDao> payloads = modelMapper.map(results,Collection.class);
        ApiResult<Collection<ExampleDao>> apiResult = ApiResult.<Collection<ExampleDao>>builder().payload(payloads).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
    }

    private ColumRequest fetchRow(Row row, Sheet sheet, ColumRequest refColumnsValues, DocumentRequest request) {
        ColumRequest exampleSheet = request.getSheet().getColumns();
        for(Row sheetRow: sheet){
            if(!isRowEmpty(sheetRow)){
                int ordinal = getNumeric(sheetRow,exampleSheet.getExample().getOrdinal());
                int rank = getNumeric(sheetRow,exampleSheet.getExample().getRank());
                int script = getNumeric(sheetRow,exampleSheet.getScript().getOrdinal());
                String payload = getText(sheetRow,exampleSheet.getExample().getText());

                int refOrdinal = refColumnsValues.getExample().getOrdinal();
                int refScript = refColumnsValues.getScript().getOrdinal();
                int refRank = refColumnsValues.getExample().getRank();

                if(ObjectUtils.nullSafeEquals(ordinal,refOrdinal)
                        && ObjectUtils.nullSafeEquals(rank,refRank)
                        && ObjectUtils.nullSafeEquals(script,refScript)
                ){{
                    refColumnsValues.getExample().setPayload(payload);
                    return refColumnsValues;
                }}
            }
        }
        throw new RuntimeException("not a valid example");
    }

    private boolean isValidWord(ColumRequest col,DocumentRequest request) {
        Sheet sheet = getByName(request.getRefSheet().getColumns().getWord().getSheet().getName(),
                request.getLanguage(), request.getVersion());

        for (Row row : sheet) {
            if (!isRowEmpty(row)) {
                int ordinal = getNumeric(row, 1);
                int script = getNumeric(row, 2);
                int rank = getNumeric(row, 6);
                int language = getNumeric(row, 3);
                int dialect = getNumeric(row, 4);

                if (ObjectUtils.nullSafeEquals(script, col.getScript().getOrdinal())
                        && ObjectUtils.nullSafeEquals(ordinal, col.getWord().getOrdinal())
                        && ObjectUtils.nullSafeEquals(rank, col.getWord().getRank())
                        && ObjectUtils.nullSafeEquals(language, col.getLanguage().getOrdinal())
                        && ObjectUtils.nullSafeEquals(dialect, col.getDialect().getOrdinal())
                ) {

                    return true;
                }
            }
        }
        return false;
    }


    @GetMapping(value = "{identifier}")
    public ResponseEntity<ApiResult<ExampleDao>> add(
            @PathVariable String identifier, @RequestParam(required = false) boolean sku,
            @RequestParam(required = false) boolean ordinal) {
        if ((ordinal && sku) || (!ordinal && !sku)) {
            throw new RuntimeException("only one of ordinal or sku must be set");
        }
        ExampleDao payload;
        if (ordinal) {
            Integer ordinalValue = Integer.parseInt(identifier);
            payload = exampleService.fetch(ordinalValue).orElseThrow();
        } else {
            UUID identifierUuid = UUID.fromString(identifier);
            payload = exampleService.fetch(identifierUuid).orElseThrow();
        }
        ApiResult<ExampleDao> apiResult = ApiResult.<ExampleDao>builder()
                .payload(payload)
                .build();

        return ResponseEntity.ok(apiResult);
    }

    @GetMapping
    public ResponseEntity<ApiResult<Collection<ExampleDao>>> retrieveAllWithExamples() {
        Collection<ExampleDao> payloads = exampleService.fetchAll();

        ApiResult<Collection<ExampleDao>> apiResult = ApiResult.<Collection<ExampleDao>>builder().payload(payloads).build();

        return ResponseEntity.ok(apiResult);
    }
}
