//package com.saint.kris.web.controller;
//
//import com.saint.kris.converter.NumericalConverter;
//import com.saint.kris.dao.ExampleDao;
//import com.saint.kris.entity.Example;
//import com.saint.kris.entity.Word;
//import com.saint.kris.model.NumberSystem;
//import com.saint.kris.model.Types;
//import com.saint.kris.model.WordModel;
//import com.saint.kris.service.WordFacade;
//import com.saint.kris.web.api.BaseLoader;
//import com.saint.kris.web.api.WordApi;
//import com.saint.kris.web.request.ColumRequest;
//import com.saint.kris.web.request.DocumentRequest;
//import com.saint.kris.web.response.ApiResult;
//import com.saint.kris.web.response.IdentifierResponse;
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.modelmapper.ModelMapper;
//import org.springframework.data.domain.Page;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.util.ObjectUtils;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.*;
//
//@RestController
//@RequestMapping("example")
//@Slf4j
//public class ExampleController extends WordApi<Example, ExampleDao> {
//    private final WordFacade<Example,ExampleDao> service;
//
//    public ExampleController(NumericalConverter numericalConverter, ModelMapper modelMapper, WordFacade<Example, ExampleDao> service) {
//        super(numericalConverter, modelMapper);
//        this.service = service;
//    }
//
//
//    @PostMapping
//    @Override
//    public ResponseEntity<ApiResult<Collection<IdentifierResponse>>> add(@RequestBody @Valid DocumentRequest request) {
//        Collection<WordModel> words = getModels(request);
//        Collection<Word> examples = new ArrayList<>();
//        for (WordModel model : words){
//           Word example =  service.add(model);
//           examples.add(example);
//        }
//        var apiResult = getApiResult(examples);
//
//        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
//    }
//
//
//    @PutMapping("word")
//    public ResponseEntity<ApiResult<Collection<ExampleDao>>> addWord(@RequestBody @Valid DocumentRequest request) {
//        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());
//
//        Collection<Example> results = new ArrayList<>();
//        ColumRequest sheetColumns = request.getSheet();
//
//        for(Row row: sheet){
//            if(!isRowEmpty(row)){
//                int rowNum = getNumeric(row, sheetColumns.getExample().getRow());
//                int rank = getNumeric(row, sheetColumns.getExample().getRank());
//                int ordinal = getNumeric(row, sheetColumns.getExample().getOrdinal());
//                int script = getNumeric(row,sheetColumns.getScript().getOrdinal());
//                int language = getNumeric(row,sheetColumns.getLanguage().getOrdinal());
//                int dialect = getNumeric(row,sheetColumns.getDialect().getOrdinal());
//                int wordOrdinal = getNumeric(row,sheetColumns.getWord().getOrdinal());
//                int wordRank = getNumeric(row,sheetColumns.getWord().getRank());
//
//
//                log.info("adding example row: {} ordinal: {},  rank {} script: {}",
//                        rowNum,ordinal,rank, script);
//                Example example = service.update(ordinal,rank,wordOrdinal,wordRank,script,language,dialect);
//                //example = service.update(example, ordinal, script, language, dialect, rank,null );
//                results.add(example);
//            }
//        }
//        Collection<ExampleDao> payloads = getModelMapper().map(results,Collection.class);
//        ApiResult<Collection<ExampleDao>> apiResult = ApiResult.<Collection<ExampleDao>>builder().payload(payloads).build();
//        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
//    }
//
//
//
//
//    @PutMapping("image")
//    public ResponseEntity<ApiResult<Collection<ExampleDao>>> addImage(@RequestBody @Valid DocumentRequest request) {
//        // get the script sheet
//        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());
//
//        Collection<Example> results = new ArrayList<>();
//
//        for(Row row: sheet){
//            if(!isRowEmpty(row)){
//                Integer imageOrdinal = getNumeric(row,request.getSheet().getImage().getOrdinal());
//                Integer imageRank = getNumeric(row,request.getSheet().getImage().getRank());
//                Integer exampleOrdinal = getNumeric(row,request.getSheet().getExample().getOrdinal());
//
//                Example example =  service.add(exampleOrdinal,imageOrdinal,imageRank);
//                results.add(example);
//            }
//        }
//
//        Collection<List<ExampleDao>> payload = getModelMapper().map(results, Collection.class);
//
//        ApiResult<Collection<List<ExampleDao>>> apiResult = ApiResult.<Collection<List<ExampleDao>>>builder()
//                .payload(payload)
//                .build();
//
//        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
//    }
//
//    @Override
//    @GetMapping
//    public ResponseEntity<ApiResult<Page<ExampleDao>>> fetchAll(
//            Integer page, Integer size, Types maya) {
//        throw new RuntimeException("not implemented");
//    }
//
//
//    @GetMapping("{identifier}")
//    @Override
//    public ResponseEntity<ApiResult<ExampleDao>> fetch(
//            @PathVariable UUID identifier
//    ) {
//        ExampleDao payload = service.fetch(identifier).orElseThrow();
//
//
//        var apiResult = ApiResult.<ExampleDao>builder()
//                .payload(payload)
//                .build();
//        return ResponseEntity.status(HttpStatus.OK).body(apiResult);
//    }
//
//}
