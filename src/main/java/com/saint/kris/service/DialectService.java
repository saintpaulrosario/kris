package com.saint.kris.service;

import com.saint.kris.dao.DialectDao;
import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.Language;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Text;
import com.saint.kris.exception.AppException;
import com.saint.kris.repository.DialectRepository;
import com.saint.kris.repository.dao.DialectDaoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.ErrorResponse;

import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class DialectService {
    private final DialectRepository dialectRepository;
    private final DialectDaoRepository dialectDaoRepository;
    private final ScriptService scriptService;
    private final LanguageService languageService;
    private final TextService textService;

    public Optional<Dialect> findByOrdinal(Integer ordinal) {
        return dialectRepository.findByOrdinal(ordinal);
    }

    public Dialect add(int scriptOrdinal, int languageOrdinal, int rowNum, int ordinal,int rank, String payload) {
        log.info("Adding dialect with scriptOrdinal={}, languageOrdinal={}, rowNum={}, ordinal={}, payload={}", scriptOrdinal, languageOrdinal, rowNum, ordinal, payload);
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

        Dialect dialect = dialectRepository.findByOrdinal(ordinal)
                .orElse(Dialect.builder()
                        .sku(UUID.randomUUID())
                        .ordinal(ordinal)
                        .build());


        dialect = dialectRepository.save(dialect);

       Text text = textService.add(dialect,script,language,dialect,rowNum,payload,rank);

        return dialect;
    }

    public Optional<Dialect> findEntityByOrdinal(int dialect) {
        return dialectRepository.findByOrdinal(dialect);
    }

    public List<DialectDao> fetchAll() {
        return dialectRepository.findAllProjectedBy();
    }
}
