//package com.saint.kris.web.controller;
//
//import com.saint.kris.converter.NumericalConverter;
//import com.saint.kris.dao.DefinitionDao;
//import com.saint.kris.dao.WordDao;
//import com.saint.kris.entity.Definition;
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
//import lombok.RequiredArgsConstructor;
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
//@RequestMapping("definition")
//public class DefinitionController extends  WordApi<Definition, DefinitionDao> {
//    private final WordFacade<Definition,DefinitionDao> wordFacade;
//
//    public DefinitionController(NumericalConverter numericalConverter, ModelMapper modelMapper, WordFacade<Definition, DefinitionDao> wordFacade) {
//        super(numericalConverter, modelMapper);
//        this.wordFacade = wordFacade;
//    }
//
//    @PostMapping
//    @Override
//    public ResponseEntity<ApiResult<Collection<IdentifierResponse>>> add(@RequestBody DocumentRequest request) {
//        Collection<WordModel> models = getModels(request);
//        Collection<Word> results = new ArrayList<>();
//        for(WordModel model: models){
//          // Word word = wordFacade.add(model);
//           results.add(null);
//        }
//
//        var apiResult = getApiResult(results);
//
//        return ResponseEntity.status(HttpStatus.CREATED).body(apiResult);
//    }
//
//    @GetMapping("{identifier}")
//    @Override
//    public ResponseEntity<ApiResult<DefinitionDao>> fetch(UUID identifier) {
//        return null;
//    }
//
//    @PostMapping("image")
//    @Override
//    public ResponseEntity<ApiResult<Collection<DefinitionDao>>> addImage(DocumentRequest request) {
//        return null;
//    }
//
//    @GetMapping
//    @Override
//    public ResponseEntity<ApiResult<Page<DefinitionDao>>> fetchAll(Integer page, Integer size, Types maya) {
//        return null;
//    }
//}
