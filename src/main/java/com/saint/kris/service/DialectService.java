package com.saint.kris.service;

import com.saint.kris.dao.DialectDao;
import com.saint.kris.dao.ScriptDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.*;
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
@Slf4j
public class DialectService extends WordFacade<Dialect,DialectDao> {
    private final DialectRepository repository;

    public DialectService(BaseService services,DialectRepository dialectRepository) {
        super(services);
        this.repository = dialectRepository;

    }


    @Override
    public Dialect add(Integer row, Integer ordinal, Integer script, Integer language, Integer dialect, Integer rank, String payload) {
        log.info("Adding dialect with script={}, language={}, row={}, ordinal={}, payload={}", script, language, row, ordinal, payload);

        Script scriptEntity = getServices().getScriptService().fetchEntity(script)
                .orElseThrow(()-> {
                    Exception e = new RuntimeException("Script not found");

                    Map<String,Object> detailMessageArguments = new HashMap<>();
                    detailMessageArguments.put("script",script);
                    detailMessageArguments.put("language",language);
                    detailMessageArguments.put("ordinal",ordinal);
                    detailMessageArguments.put("row",row);
                    detailMessageArguments.put("payload",payload);

                    ErrorResponse errorResponse = ErrorResponse
                            .builder(e, HttpStatus.NOT_FOUND, "Script.ordinal")
                            .detailMessageArguments(detailMessageArguments)
                            .build();

                    return new AppException("please provided an existing script", errorResponse);
                });

        Language languageEntity = getServices().getLanguageService().fetchEntity(language)
                .orElseThrow(()-> {
                    Exception e = new RuntimeException("language not found");

                    ErrorResponse errorResponse = ErrorResponse
                            .builder(e, HttpStatus.NOT_FOUND, "language.ordinal")
                            .detailMessageArguments(Map.of("language",Map.of("ordinal",script)))
                            .build();

                    return new AppException("please provided an existing language", errorResponse);
                });

        Dialect dialectEntity = fetchEntity(ordinal)
                .orElse(Dialect.builder()
                        .ordinal(ordinal)
                        .build());


        dialectEntity = repository.save(dialectEntity);

        Text text = getServices().getTextService().add(dialectEntity,scriptEntity,languageEntity,dialectEntity,row,payload,rank);
        return dialectEntity;
    }

    @Override
    public Optional<DialectDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Optional<DialectDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }


    @Override
    public Optional<Dialect> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Dialect> fetchEntity(UUID ordinal) {
        return null;
    }

    @Override
    public Collection<DialectDao> fetchAll() {
        return repository.findAllProjectedBy();
    }
}
