package com.saint.kris.web.controller;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.ExampleDao;
import com.saint.kris.entity.Example;
import com.saint.kris.model.Types;
import com.saint.kris.service.ExampleService;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.request.ColumRequest;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<ApiResult<Collection<IdentifierDao>>> add(@RequestBody @Valid DocumentRequest request) {
        Sheet refSheet = getByName(request.getRefSheet().getName(), request.getLanguage(), request.getVersion());
        Sheet sheet = getByName(request.getSheet().getName(), request.getLanguage(), request.getVersion());

        Collection<Example> results = new ArrayList<>();
        ColumRequest refColumns = request.getRefSheet().getColumns();
        ColumRequest sheetColumns = request.getSheet().getColumns();

        for (Row row : sheet) {
            for (Row refRow : refSheet) {
                if (!(isRowEmpty(refRow) || isRowEmpty(row))) {

                    int refOrdinal = getNumeric(row, refColumns.getExample().getOrdinal());
                    int refRank = getNumeric(row, refColumns.getExample().getRank());

                    int exampleRow = getNumeric(refRow, sheetColumns.getExample().getRow());
                    int exampleRank = getNumeric(refRow, sheetColumns.getExample().getRank());
                    int exampleOrdinal = getNumeric(refRow, sheetColumns.getExample().getOrdinal());


                    int wordRank = getNumeric(refRow, refColumns.getWord().getRank());
                    int wordOrdinal = getNumeric(refRow, refColumns.getWord().getOrdinal());

                    String payload = getText(row, sheetColumns.getExample().getText());


                    int script = getNumeric(row, sheetColumns.getScript().getOrdinal());
                    int dialect = getNumeric(refRow, refColumns.getDialect().getOrdinal());
                    int language = getNumeric(refRow, refColumns.getLanguage().getOrdinal());


                    if (refColumns.getExample().getReference().isOrdinal()
                            && refColumns.getExample().getReference().isRank()) {
                        if(Objects.equals(refOrdinal, exampleOrdinal)
                                && Objects.equals(refRank, exampleRank)){
                    log.info("adding example row: {} ordinal: {}, payload: {} script: {}, language {} , dialect: {} for word: {} with rank: {}",
                            exampleRow,exampleOrdinal,payload,script,language,dialect,wordOrdinal,wordRank);
                            Example example = exampleService.add(exampleRow, exampleOrdinal, script, language, dialect, refRank, payload,null, Types.EXAMPLE);

                            // should be work rank here
                            example = exampleService.add(example,script,language,dialect,wordOrdinal,wordRank);
                            results.add(example);
                        }
                    }

                }
            }
        }

        Collection<IdentifierDao> response = modelMapper.map(results, Collection.class);

        ApiResult<Collection<IdentifierDao>> apiResult = ApiResult.<Collection<IdentifierDao>>builder()
                .payload(response)
                .build();

        return ResponseEntity.status(201).body(apiResult);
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
