package com.saint.kris.web.controller;

import com.saint.kris.dto.WordDto;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.loader.BaseLoader;
import com.saint.kris.web.request.*;
import com.saint.kris.web.response.ApiResult;
import jakarta.validation.Payload;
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
public class ScriptLoaderController extends BaseLoader {
    private final WordController wordController;

    @PostMapping
    public ResponseEntity load(@RequestBody @Valid LoadRequest request){
        List<List<Integer>> references = getReferences(request.getLanguage(), request.getVersion(), request.getReference());
        Sheet sheet = getByName(request.getSheetName(), request.getLanguage(), request.getVersion());

        List<Integer> rowReferences = references.getFirst();

        List<WordDto> responses = new ArrayList<>();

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
                                .content(contentRequest)
                                .types(Collections.singletonList(request.getType()))
                                .build();

                        WordRequest wordRequest =  WordRequest.builder()
                                .ordinal(ordinalNum)
                                .texts(Collections.singletonList(textRequest))
                                .build();

                        ResponseEntity<ApiResult<WordDto>> apiResponse =  wordController.add(wordRequest);
                        WordDto payload = apiResponse.getBody().getPayload();
                        responses.add(payload);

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
