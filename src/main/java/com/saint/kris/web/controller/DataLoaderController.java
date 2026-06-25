//package com.saint.kris.web.controller;
//
//import com.saint.kris.entity.Image;
//import com.saint.kris.entity.Word;
//import com.saint.kris.model.MediaRequest;
//import com.saint.kris.web.api.BaseLoader;
//import com.saint.kris.web.request.*;
//import com.saint.kris.web.response.ApiResult;
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.ArrayList;
//import java.util.List;
//
//// load script
//// load language
//// load dialect
////load type
//@RestController
//@RequestMapping("load")
//@RequiredArgsConstructor
//public class DataLoaderController extends BaseLoader {
//    private final WordController wordController;
//
//    @PostMapping
//    public ResponseEntity load(@RequestBody @Valid LoadRequest request) {
//        List<List<Integer>> references = getReferences(request.getLanguage(), request.getVersion(), request.getReference());
//        Sheet sheet = getByName(request.getSheetName(), request.getLanguage(), request.getVersion());
//
//        List<Integer> rowReferences = references.get(0);
//        List<Integer> ordinalReferences = references.get(1);
//
//        List<Object> responses = new ArrayList<>();
//
//        for (Row row : sheet) {
//            if (!isRowEmpty(row) && row.getRowNum() < request.getLimitRow()) {
//                // TODO set default values
//                int rowNum = getNumeric(row, request.getRow());
//                Integer ordinal = getNumeric(row, request.getOrdinal());
//                int script = getNumeric(row, request.getScript());
//                Integer lang = getNumeric(row, request.getLang());
//                int dialect = getNumeric(row, request.getDialect());
//                List<Integer> types = getNumericList(row, 5);
//                Integer root = getNumeric(row, 7);
//                String payload = getText(row, request.getPayload());
//                Integer rank = getNumeric(row, 9);
//                List<Integer> sounds = getNumericList(row, 10);
//                List<Integer> images = getNumericList(row, 11);
//
//                    if (ordinalReferences.contains(ordinal)) {
//
//                        List<MediaRequest> soundRequests = getMediaRequest(sounds, dialect, ordinal, rank, "sound");
//
//                        ContentRequest contentRequest = ContentRequest.builder()
//                                .row(rowNum)
//                                .ordinal(ordinal)
//                                .payload(payload)
//                                .script(script)
//                                .language(lang)
//                                .dialect(dialect)
//                                .root(root)
//                                .sounds(soundRequests)
//                                .types(types)
//                                .build();
//
//                        TextRequest textRequest = TextRequest.builder()
//                                .row(rowNum)
//                                .ordinal(ordinal)
//                                .language(lang)
//                                .script(script)
//                                .dialect(dialect)
//                                .content(contentRequest)
//                                .types(types)
//                                .build();
//
//
//                    List<MediaRequest> imageRequests = getMediaRequest(images, dialect, ordinal, rank, "image");
//
//
//                        WordRequest wordRequest = WordRequest.builder()
//                                .ordinal(ordinal)
//                                .row(rowNum)
//                                .text(textRequest)
//                                .images(imageRequests)
//                                .build();
//
//
//
//                        ResponseEntity<ApiResult<Word>> wordApiResponse = wordController.add(wordRequest);
//                        responses.add(wordApiResponse.getBody().getPayload());
//                    }
//
//            }
//
//        }
//        return ResponseEntity.ok().body(responses);
//    }
//
//
//    private boolean refHasOrdinals(List<Integer> references, List<Integer> ordinals) {
//        for (Integer ordinal : ordinals) {
//            if (references.contains(ordinal)) {
//                return true;
//            }
//        }
//        return false;
//    }
//
//    private boolean correlate(int rowNum, List<Integer> ordinalNum, List<List<Integer>> references) {
//        for (List<Integer> reference : references) {
//            if (reference.contains(rowNum) && reference.contains(ordinalNum)) {
//            }
//        }
//        return false;
//    }
//
//    // TODO validate both row and ordinal refereences
//    // maybe use map to store references
////    private List<List<Integer>> getReferences(String language, int version, ReferenceRequest request) {
////        var scripts = getByName(request.getSheetName(), language, version);
////
////        List<List<Integer>> references = new ArrayList<>();
////        List<Integer> rowReferences = new ArrayList<>();
////        List<Integer> ordinalReferences = new ArrayList<>();
////
////        for (Row row : scripts) {
////            if (row.getRowNum() > 0 && !isRowEmpty(row)) {
////                // todo check if specified rows or orindlas need to be loaded
////                if (request.isSearchByRow()) {
////                    // find all rows Refences
////                    int rowRefNum = getNumeric(row, request.getRefCol());
////                    rowReferences.add(rowRefNum);
////
////                }
////                if (request.isSearchByOrdinal()) {
////
////                    int rowRefNum = getNumeric(row, request.getRefCol());
////                    ordinalReferences.add(rowRefNum);
////                }
////            }
////        }
////
////        references.add(rowReferences);
////        references.add(ordinalReferences);
////        return references;
////    }
//}
