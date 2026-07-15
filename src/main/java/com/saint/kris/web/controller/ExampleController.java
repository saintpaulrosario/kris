package com.saint.kris.web.controller;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.ExampleDao;
import com.saint.kris.entity.Example;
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
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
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

        Map<Integer, Collection<ColumRequest>> validationKeys = new HashMap<>();

        for (Row row : sheet) {
            for (Row refRow : refSheet) {
                if (!(isRowEmpty(refRow) || isRowEmpty(row))) {

                    int refOrdinal = getNumeric(refRow, refColumns.getExample().getOrdinal());
                    int refRank = getNumeric(refRow, refColumns.getExample().getRank());

                    int exampleRow = getNumeric(row, sheetColumns.getExample().getRow());
                    int exampleRank = getNumeric(row, sheetColumns.getExample().getRank());
                    int exampleOrdinal = getNumeric(row, sheetColumns.getExample().getOrdinal());


                    int wordRank = getNumeric(refRow, refColumns.getWord().getRank());
                    int wordOrdinal = getNumeric(refRow, refColumns.getWord().getOrdinal());

                    String payload = getText(row, sheetColumns.getExample().getText());


                    int script = getNumeric(row, sheetColumns.getScript().getOrdinal());
                    int dialect = getNumeric(refRow, refColumns.getDialect().getOrdinal());
                    int language = getNumeric(refRow, refColumns.getLanguage().getOrdinal());


                    if (refColumns.getExample().getReference().getOrdinal()
                            && refColumns.getExample().getReference().getRank()) {
                        if (Objects.equals(refOrdinal, exampleOrdinal)
                                && Objects.equals(refRank, exampleRank)) {
                            //todo validate in word

                            ColumRequest col = new ColumRequest();
                            col.setWord(KeyValuePair.builder()
                                    .ordinal(wordOrdinal)
                                    .rank(wordRank)
                                    .build());
                            col.setScript(KeyValuePair.builder().ordinal(script).build());
                            col.setDialect(KeyValuePair.builder().ordinal(dialect).build());
                            col.setLanguage(KeyValuePair.builder().ordinal(language).build());
                            col.setExample(KeyValuePair.builder()
                                    .row(exampleRow)
                                    .ordinal(exampleOrdinal)
                                    .rank(exampleRank)
                                    .payload(payload)
                                    .build());
                            if (!validationKeys.containsKey(wordOrdinal)) {
                                validationKeys.put(wordOrdinal, new ArrayList<>());
                            }
                            validationKeys.get(wordOrdinal).add(col);
                        }
                    }

                }
            }
        }

        Collection<ColumRequest> validationResult = validationKeys(validationKeys, request);
        if (ObjectUtils.isEmpty(validationResult)) {
            for (ColumRequest item : validationResult) {
                int row = item.getExample().getRow();
                int ordinal = item.getExample().getOrdinal();
                int rank = item.getExample().getRank();
                int script = item.getScript().getOrdinal();
                int dialect = item.getDialect().getOrdinal();
                int language = item.getLanguage().getOrdinal();
                String payload = item.getExample().getPayload();
                int wordOrdinal = item.getWord().getOrdinal();
                int wordRank = item.getWord().getRank();
                log.info("adding example row: {} ordinal: {}, payload: {} script: {}, language {} , dialect: {} for word: {} with rank: {}",
                        row, ordinal, payload, script, language, dialect, wordOrdinal, wordRank);
                Example example = exampleService.add(row, ordinal, script, language, dialect, rank, payload, null, wordOrdinal, wordRank, Types.EXAMPLE);

                results.add(example);

                Collection<IdentifierDao> response = modelMapper.map(results, Collection.class);

                ApiResult<Collection<IdentifierDao>> apiResult = ApiResult.<Collection<IdentifierDao>>builder()
                        .payload(response)
                        .build();

                return ResponseEntity.status(201).body(apiResult);
            }

        }
        throw new RuntimeException(validationKeys.toString());

    }

    private Collection<ColumRequest> validationKeys(Map<Integer, Collection<ColumRequest>> keys, DocumentRequest request) {
        Sheet sheet = getByName(request.getRefSheet().getColumns().getWord().getSheet().getName(),
                request.getLanguage(), request.getVersion());

        Collection<ColumRequest> errors = new ArrayList<>();
        for (Row row : sheet) {
            if (!isRowEmpty(row)) {
                int ordinal = getNumeric(row, 1);
                if (keys.containsKey(ordinal)) {
                    for (ColumRequest col : keys.get(ordinal)) {
                        int script = getNumeric(row, 2);
                        int rank = getNumeric(row, 6);
                        int language = getNumeric(row, 3);
                        int dialect = getNumeric(row, 4);

                        if (!(ObjectUtils.nullSafeEquals(script, col.getScript().getOrdinal())
                                && ObjectUtils.nullSafeEquals(ordinal, col.getWord().getOrdinal())
                                && ObjectUtils.nullSafeEquals(rank, col.getWord().getRank())
                                && ObjectUtils.nullSafeEquals(language, col.getLanguage().getOrdinal())
                                && ObjectUtils.nullSafeEquals(dialect, col.getDialect().getOrdinal())
                        )) {
                            errors.add(col);
                        }

                    }
                }
            }
        }
        return errors;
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
