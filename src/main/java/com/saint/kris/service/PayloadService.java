package com.saint.kris.service;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.dao.SoundDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.PayloadRepository;
import jakarta.validation.constraints.Positive;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class PayloadService extends PayloadFacade<Payload,PayloadDao> {
    private final PayloadRepository repository;
    private final MediumFacade<Sound, SoundDao> soundService;

    public PayloadService(PayloadRepository repository, MediumFacade<Sound, SoundDao> soundService, BaseService service) {
        super(service);
        this.repository = repository;
        this.soundService = soundService;
    }



    @Override
    public Payload add(Word word,Word script, Text text, Content content, String value) {
        return fetchByOrdinalValueAndScript(content.getOrdinal(), value, script.getOrdinal())
                    .orElseGet(()-> repository.save(Payload.builder()
                            .ordinal(text.getOrdinal())
                            .word(word)
                            .text(text)
                                    .value(value)
                            .script(script)
                            .content(content)
                            .build()));
    }

    private Optional<Payload> fetchByOrdinalValueAndScript(Integer ordinal, String value,Integer script) {
        return repository.fetchByOrdinalValueAndScript(ordinal,value,script);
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

    @Override
    public Payload add(Integer ordinal, Integer rank, Integer soundOrdinal, Integer soundRank, Integer dialect) {
        log.info("add sound ordinal {} rank {} for word with ordinal {} and rank {}",soundOrdinal,soundRank,ordinal,rank);
        Payload payload = fetchByOrdinalRankAndDialect(ordinal,rank,dialect).orElseThrow();
        Optional<Sound> payloadSound = payload.getSounds().stream()
                .filter(sound -> soundOrdinal.equals(sound.getOrdinal())&&
                soundRank.equals(soundOrdinal) &&
                sound.getDialects().stream()
                        .map(Identifier::getOrdinal).toList().contains(dialect)).findAny();

        if(payloadSound.isEmpty()){
            Sound sound = soundService.fetchByOrdinalRankAndDialect(soundOrdinal,soundRank,dialect).orElseThrow();
            payload.getSounds().add(sound);
            return repository.save(payload);
        }

        return payload;
    }

    @Override
    public Optional<Payload> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect) {
        return repository.fetchByOrdinalRankDialectAndType(ordinal,rank,dialect,"WORD");
    }

    @Override
    public Optional<Payload> fetchByScriptandOrdinal(Integer script, Integer ordinal) {
        return repository.fetchByScriptOrdinalAndType(script, ordinal,"WORD");
    }

    @Override
    public Payload add(Word word, Word script, Text textEntity, String text) {
        return null;
    }

    @Override
    public Optional<Payload> fetchByOrdinalRankAndScript(Integer ordinal, Integer rank, Integer script) {
        return repository.fetchByOrdinalRankAndScript(ordinal,rank,script);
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
