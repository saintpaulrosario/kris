package com.saint.kris.web.controller;

import com.saint.kris.dto.WordDto;
import com.saint.kris.entity.Script;
import com.saint.kris.web.api.BaseLoader;
import com.saint.kris.web.request.*;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("load")
@RequiredArgsConstructor
public class DataLoaderController extends BaseLoader {
    private final WordController wordController;
    private final ScriptController scriptController;


    @PostMapping
    public ResponseEntity load(@RequestBody @Valid LoadRequest request){
        List<List<Integer>> references = getReferences(request.getLanguage(), request.getVersion(), request.getReference());
        Sheet sheet = getByName(request.getSheetName(), request.getLanguage(), request.getVersion());

        List<Integer> rowReferences = references.getFirst();

        List<Object> responses = new ArrayList<>();

        for(Row row : sheet) {
            if(row.getRowNum() > 0){
                if(!isRowEmpty(row)){
                    int rowNum = getNumeric(row, request.getRowColNum()-1);
                    int ordinalNum = getNumeric(row, request.getOrdinalColNum()-1);

                    if(rowReferences.contains(rowNum)){
                        String body = getText(row, request.getBodyColumn()-1);

                        ContentRequest contentRequest = ContentRequest.builder()
                                .row(rowNum)
                                .ordinal(ordinalNum)
                                .body(body)
                                .type(request.getType())
                                .build();

                        TextRequest textRequest = TextRequest.builder()
                                .row(rowNum)
                                .ordinal(ordinalNum)
                                .contents(Arrays.asList(contentRequest))
                                .types(Collections.singletonList(request.getType()))
                                .build();

                        WordRequest wordRequest =  WordRequest.builder()
                                .ordinal(ordinalNum)
                                .texts(Collections.singletonList(textRequest))
                                .build();

                        switch (request.getType()){
                            case SCRIPT:
                                ResponseEntity<ApiResult<Script>> scriptApiResponse = scriptController.add(wordRequest);
                                responses.add(scriptApiResponse.getBody().getPayload());
                                break;
                            case LANGUAGE:
                                //ResponseEntity<ApiResult<WordDto>> langApiResponse = scriptController.add(wordRequest);
                                break;
                            case WORD:
                                ResponseEntity<ApiResult<WordDto>> wordApiResponse = wordController.add(wordRequest);
                                responses.add(wordApiResponse.getBody().getPayload());
                            default:
                                break;
                        }

                    }

                }

            }
        }
        return ResponseEntity.ok().body(responses);
    }

    // TODO validate both row and ordinal refereences
    // maybe use map to store references
    private List<List<Integer>> getReferences(String language, int version,ReferenceRequest request){
        var scripts = getByName(request.getSheetName(), language, version);

        List<List<Integer>> references = new ArrayList<>();
        List<Integer> rowReferences = new ArrayList<>();
        List<Integer> ordinalReferences = new ArrayList<>();

        for(Row row : scripts) {
            if(row.getRowNum() > 0 && !isRowEmpty(row)) {
                if(request.isSearchByRow()){
                    // find all rows Refences
                    int rowRefNum = getNumeric(row, request.getRowColNum()-1);
                    rowReferences.add(rowRefNum);

                }if (request.isSearchByOrdinal()){

                    int rowRefNum = getNumeric(row, request.getOrdinalColNum()-1);
                    ordinalReferences.add(rowRefNum);
                }
            }
        }

        references.add(rowReferences);
        references.add(ordinalReferences);
        return references;
    }
}
