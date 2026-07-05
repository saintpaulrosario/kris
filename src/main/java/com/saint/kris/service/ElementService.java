package com.saint.kris.service;

import com.saint.kris.entity.*;
import com.saint.kris.exception.AppException;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.DialectRepository;
import com.saint.kris.repository.ElementRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.ErrorResponse;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ElementService {
    private final ElementRepository elementRepository;
    private final ScriptService scriptService;
    private final LanguageService languageService;
    private final TextService textService;
    private final DialectRepository dialectRepository;

    public Element add(int scriptOrdinal, int languageOrdinal, int dialectOrdinal,int rowNum, int ordinal, int rank, String payload) {

        log.info("Adding dialect with scriptOrdinal={}, languageOrdinal={}, dialectOrdinal={}," +
                        " rowNum={}, ordinal={}, payload={}",
                scriptOrdinal, languageOrdinal, dialectOrdinal, rowNum, ordinal, payload);
        Script script = scriptService.findEntityByOrdinal(scriptOrdinal)
                .orElseThrow(()-> {
                    Exception e = new RuntimeException("Script not found");

                    Map<String,Object> detailMessageArguments = new HashMap<>();
                    detailMessageArguments.put("script",scriptOrdinal);
                    detailMessageArguments.put("language",languageOrdinal);
                    detailMessageArguments.put("ordinal",ordinal);
                    detailMessageArguments.put("rowNum",rowNum);
                    detailMessageArguments.put("payload",payload);

                    ErrorResponse errorResponse = ErrorResponse
                            .builder(e, HttpStatus.NOT_FOUND, "Script.ordinal")
                            .detailMessageArguments(detailMessageArguments)
                            .build();

                    return new AppException("please provided an existing script", errorResponse);
                });

        Language language = languageService.findByOrdinal(languageOrdinal)
                .orElseThrow(()-> {
                    Exception e = new RuntimeException("language not found");

                    ErrorResponse errorResponse = ErrorResponse
                            .builder(e, HttpStatus.NOT_FOUND, "language.ordinal")
                            .detailMessageArguments(Map.of("language",Map.of("ordinal",scriptOrdinal)))
                            .build();

                    return new AppException("please provided an existing language", errorResponse);
                });

        Dialect dialect = dialectRepository.findByOrdinal(dialectOrdinal).orElseThrow(()-> new RuntimeException("dialect not found"));

        Element element = elementRepository.findByOrdinal(ordinal).orElseGet(()->
                elementRepository.save(Element.builder()
                .ordinal(ordinal)
                .build()));

        element = elementRepository.save(element);
        Text text = textService.add(element,script,language,dialect,null,rowNum,payload,rank);

        return element;
    }

    public List<Element> findEntitiesByOrdinals(List<Integer> elements) {
        return elementRepository.findAllByOrdinalIn(elements);
    }
}
