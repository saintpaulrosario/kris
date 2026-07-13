package com.saint.kris.service;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.PayloadRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Service
public class PayloadService extends PayloadFacade<Payload> {
    private final PayloadRepository payloadRepository;

    public PayloadService(BaseService services,PayloadRepository payloadRepository) {
        super(services);
        this.payloadRepository = payloadRepository;
    }

    @Override
    public Payload add(Word word,Word script, Word language, Word dialect, Text text,
                       Content content, Integer row, String value, Integer rank,Integer root) {
        Payload payload;

        if(ObjectUtils.isEmpty(language)){
            payload = payloadRepository.findByOrdinalRankAndScript(word.getOrdinal(),rank,script.getOrdinal()).orElse(null);
        }
        else if(ObjectUtils.isEmpty(dialect)){
            payload = payloadRepository.findByOrdinalRankScriptAndLanguage(content.getOrdinal(),rank,script.getOrdinal(),language.getOrdinal())
                    .orElse(null);

        }else{
             payload = findByOrdinalRankScriptLanguageAndDialect(content.getOrdinal(),rank,script.getOrdinal(),language.getOrdinal(),dialect.getOrdinal())
                    .orElse(null);
        }

        if(ObjectUtils.isEmpty(payload)){
            payload = Payload.builder()
                    .ordinal(text.getOrdinal())
                    .rank(rank)
                    .script(script)
                    .content(content)
                    .value(value)
                    .build();
        }

        payload.setWord(word);
        payload.setText(text);
        payload.setValue(value);
        payload.setRow(row);
        payload.setDialect(dialect);
        payload.setLanguage(language);

        payload = payloadRepository.save(payload);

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
        Payload payload = findByOrdinalRankScriptLanguageAndDialect(ordinal,rank,script,language,dialect).orElseThrow();
        payload.getExamples().add(example);
        return payloadRepository.save(payload);
    }
}
