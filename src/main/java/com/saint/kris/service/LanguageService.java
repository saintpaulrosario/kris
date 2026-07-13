package com.saint.kris.service;

import com.saint.kris.dao.LanguageDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Language;
import com.saint.kris.entity.Script;
import com.saint.kris.exception.AppException;
import com.saint.kris.repository.LanguageRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.ErrorResponse;

import java.util.*;

@Service
@Slf4j
public class LanguageService extends WordFacade<Language,LanguageDao> {
    private final LanguageRepository repository;

    public LanguageService(BaseService services, LanguageRepository languageRepository) {
        super(services);
        this.repository = languageRepository;
    }

    @Override
    public Language add(Integer row, Integer ordinal, Integer script, Integer language, Integer dialect, Integer rank, String payload) {
        log.info("Adding language with row {}, ordinal {}, script ordinal {}, payload {}, rank {}", row, ordinal, script, payload, rank);

        Script scriptEntity = getServices().getScriptService().fetchEntity(script).orElseThrow(() -> {

                    Exception e = new RuntimeException("Script not found");
                    Map<String,Object> detailMessageArguments = new HashMap<>();
                    detailMessageArguments.put("script",Map.of("ordinal",script));

                    var error = ErrorResponse.builder(e, HttpStatus.NOT_FOUND,"script.ordinal")
                            .detailMessageArguments(detailMessageArguments).build();

                    return new AppException("Please provided a non existing script's ordinal", error);
                }
        );

        Language languageEntity = fetchEntity(ordinal).orElseGet(()-> repository.save(Language.builder()
                        .ordinal(language)
                .build()));

        getServices().getTextService().add(languageEntity,scriptEntity,languageEntity,null,row,payload,rank);

        return languageEntity;
    }

    @Override
    public Optional<LanguageDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Optional<LanguageDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Collection<LanguageDao> fetchAll() {
        return repository.findAllProjectedBy();
    }

    @Override
    public Optional<Language> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Language> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }
}
