package com.saint.kris.service;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import com.saint.kris.repository.PayloadRepository;
import lombok.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Service
public class PayloadService extends PayloadFacade<Payload,PayloadDao> {
    private final PayloadRepository payloadRepository;

    public PayloadService(BaseService services,PayloadRepository payloadRepository) {
        super(services);
        this.payloadRepository = payloadRepository;
    }

    @Override
    public Payload add(@NonNull Word word, @NonNull Word script, Word language, Word dialect, @NonNull Text text,
                       @NonNull Content content, Integer row, String value, Integer rank, Integer root, @NonNull Types type) {
        Payload payload;

        switch (type){
            case SCRIPT -> {
                payload = payloadRepository.findByOrdinalRankAndScript(content.getOrdinal(),rank,script.getOrdinal())
                        .orElseGet(()-> payloadRepository.save(Payload.builder()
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
                payload = payloadRepository.findByOrdinalRankScriptAndLanguage(content.getOrdinal(),rank,script.getOrdinal(),language.getOrdinal())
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
        return payloadRepository.findByOrdinalRankScriptLanguageAndDialect(ordinal, rank, script, language, dialect);
    }

    public Optional<PayloadDao> findBySku(UUID identifier) {
        return payloadRepository.findProjectedBySku(identifier);
    }


    public Collection<PayloadDao> findAll() {
        return payloadRepository.findAllProjectedBy();
    }

    public Collection<PayloadDao> findAllWithExamples() {
        return payloadRepository.findProjectedByExamplesNotEmpty();
    }

    public Payload update(Example example, int script, int language, int dialect, int ordinal, int rank) {
        try {
            Payload payload = findByOrdinalRankScriptLanguageAndDialect(ordinal,rank,script,language,dialect).orElseThrow();
            payload.getExamples().add(example);
            return payloadRepository.save(payload);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
