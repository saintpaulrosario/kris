package com.saint.kris.service;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.dao.SoundDao;
import com.saint.kris.dao.WordPayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.WordPayloadRepository;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class WordPayloadService extends PayloadFacade<Word, WordText, WordContent, WordPayload, WordPayloadDao> {
    private final WordPayloadRepository repository;
    private final BaseService services;
    private final MediumFacade<Sound, SoundDao> soundService;


    @Override
    public WordPayload add(Word word, Script script, WordText text, WordContent content, String value) {
        WordPayload wordPayload = fetchByOrdinalAndScript(word.getOrdinal(),script.getOrdinal())
                .orElse(WordPayload.builder()
                        .ordinal(word.getOrdinal())
                        .word(word)
                        .text(text)
                        .content(content)
                        .script(script)
                        .value(value)
                        .build());

        wordPayload = repository.save(wordPayload);
        return wordPayload;
    }

    @Override
    public WordPayload add(WordContent content, Integer rank, Script scriptEntity, Language language, Integer dialect) {
        boolean existsByScript = existsByOrdinalAndScript(content.getOrdinal(),scriptEntity.getOrdinal());
        boolean exist = existsByOrdinalScriptLanguageAndDialect(content.getOrdinal(),scriptEntity.getOrdinal(),language.getOrdinal(),dialect);
        if(!existsByScript){
           throw new RuntimeException();
        }
       WordPayload wordPayload = fetchByOrdinalAndScript(content.getOrdinal(),scriptEntity.getOrdinal()).orElseThrow();
        if (!exist){

            Dialect dialectEntity = services.getDialectService().fetchEntity(dialect).orElseThrow();
            wordPayload.getLanguages().add(language);
            wordPayload.getDialects().add(dialectEntity);
            wordPayload = repository.save(wordPayload);
        }
       return wordPayload;
    }

    @Override
    public Optional<WordPayload> fetchByOrdinalScriptLanguageAndDialect(Integer ordinal, Integer script, Integer language, Integer dialect) {
        return repository.fetchEntityByOrdinalScriptDialectAndLanguage(ordinal, script, language,dialect);
    }

    @Override
    public boolean existsByOrdinalScriptLanguageAndDialect(Integer ordinal, Integer script, Integer language, Integer dialect) {
        return repository.existsByOrdinalScriptLanguageAndDialect(ordinal,script,language,dialect);
    }

    @Override
    public Optional<WordContent> fetchBySkuLanguageAndDialect(String sku, String language, String dialect) {
        return Optional.empty();
    }

    @Override
    public boolean existsByOrdinalAndScript(Integer ordinal, Integer script) {
        return repository.existsByOrdinalAndScript(ordinal,script);
    }


    @Override
    public Optional<WordPayload> fetchEntity(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Optional<WordPayload> fetchEntity(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<WordPayloadDao> fetch(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Optional<WordPayloadDao> fetch(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<WordPayload> fetchByOrdinalAndScript(Integer ordinal, Integer script) {
        return Optional.empty();
    }
}
