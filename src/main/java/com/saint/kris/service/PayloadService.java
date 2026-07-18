package com.saint.kris.service;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import com.saint.kris.repository.PayloadRepository;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class PayloadService extends PayloadFacade<Payload,PayloadDao> {
    private final PayloadRepository repository;

    public PayloadService(BaseService services,PayloadRepository repository) {
        super(services);
        this.repository = repository;
    }

    @Override
    public Payload add(@NonNull Word word, @NonNull Word script, Word language, Word dialect, @NonNull Text text,
                       @NonNull Content content, Integer row, String value, Integer rank, Integer root, @NonNull Types type) {
        Payload payload;

        switch (type){
            case SCRIPT -> {
                payload = repository.findByOrdinalRankAndScript(content.getOrdinal(),rank,script.getOrdinal())
                        .orElseGet(()-> repository.save(Payload.builder()
                                .ordinal(content.getOrdinal())
                                .rank(rank)
                                .row(row)
                                .word(word)
                                .script(script)
                                .language(language)
                                .dialect(dialect)
                                .text(text)
                                .content(content)
                                .value(value)
                                .build()));
            }
            case LANGUAGE -> {
                payload = repository.findByOrdinalRankScriptAndLanguage(content.getOrdinal(),rank,script.getOrdinal(),language.getOrdinal())
                        .orElseGet(()-> Payload.builder()
                                .ordinal(text.getOrdinal())
                                .rank(rank)
                                .word(word)
                                .row(row)
                                .text(text)
                                .script(script)
                                .language(language)
                                .dialect(dialect)
                                .content(content)
                                .value(value)
                                .build());
            }
            default -> payload = findByOrdinalRankScriptLanguageAndDialect(content.getOrdinal(),rank,script.getOrdinal(),language.getOrdinal(),dialect.getOrdinal())
                    .orElseGet(()-> Payload.builder()
                            .ordinal(text.getOrdinal())
                            .rank(rank)
                            .row(row)
                            .word(word)
                            .text(text)
                            .script(script)
                            .language(language)
                            .dialect(dialect)
                            .content(content)
                            .value(value)
                            .build());

        }

        return payload;
    }

    @Override
    public Optional<Payload> findByOrdinalRankScriptLanguageAndDialect(Integer ordinal, Integer rank, Integer script, Integer language, Integer dialect) {
        return repository.findByOrdinalRankScriptLanguageAndDialect(ordinal, rank, script, language, dialect,"WORD");
    }

    @Override
    public Optional<Payload> fetchEntity(UUID sku) {
        return repository.findBySkuAndType(sku,"WORD");
    }

    @Override
    public Optional<Payload> fetchEntity(Integer ordinal) {
        return repository.findByOrdinalAndType(ordinal,"WORD");
    }

    @Override
    public Optional<PayloadDao> fetch(UUID sku) {
        return repository.findProjectedBySkuAndType(sku,"WORD");
    }

    @Override
    public Optional<PayloadDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinalAndType(ordinal,"WORD");
    }

    @Override
    public Collection<PayloadDao> fetchAll() {
        return repository.findAllProjectedByType("WORD");
    }

    @Override
    public Optional<Payload> fetchByOrdinalRankLanguageAndDialect(Integer ordinal, Integer rank, Integer language, Integer dialect) {
        return  repository.fetchByOrdinalRankLanguageAndDialect(ordinal,rank,language,dialect,"WORD");
    }

    public Payload update(Example example, int script, int language, int dialect, int ordinal, int rank) {
        try {
            log.info("finding word payload for example {} with scrip {} language{} , dialect {} ordinal {} rank {}", example.getOrdinal(), script,language,dialect,ordinal,rank);
            Payload payload = findByOrdinalRankScriptLanguageAndDialect(ordinal,rank,script,language,dialect).orElseThrow(()-> new RuntimeException("Payload not found"));
            payload.getExamples().add(example);
            return repository.save(payload);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
