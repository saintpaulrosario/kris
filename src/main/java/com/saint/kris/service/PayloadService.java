package com.saint.kris.service;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.dao.SoundDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import com.saint.kris.repository.PayloadRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class PayloadService extends PayloadFacade<Word,Payload,PayloadDao> {
    private final PayloadRepository repository;
    private final MediumFacade<Sound, SoundDao> soundService;


    @Override
    public Payload add(@NonNull Word word, @NonNull Word script, Word language, Word dialect, @NonNull Text text,
                       @NonNull Content content, Integer row, String value, Integer rank, Integer root) {

        Payload payload = findByOrdinalRankScriptLanguageAndDialect(content.getOrdinal(),rank,script.getOrdinal(),language.getOrdinal(),dialect.getOrdinal())
                    .orElse(Payload.builder()
                            .ordinal(text.getOrdinal())
                            .rank(rank)
                            .word(word)
                            .text(text)
                            .script(script)
                            .content(content)
                            .value(value)
                            .build());

        payload.getDialects().add(dialect);
        payload.getLanguages().add(language);
        payload = repository.save(payload);
        return payload;
    }

    @Override
    public Optional<Payload> findByOrdinalRankScriptLanguageAndDialect(Integer ordinal, Integer rank, Integer script, Integer language, Integer dialect) {
        return repository.fetchByOrdinalRankScriptLanguageAndDialect(ordinal, rank, script, language, dialect);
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
        //return  repository.fetchByOrdinalRankLanguageAndDialect(ordinal,rank,language,dialect,"WORD");
        return null;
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
        //return repository.fetchByOrdinalRankDialectAndType(ordinal,rank,dialect,"WORD");
        return null;
    }

    @Override
    public Optional<Payload> fetchByScriptandOrdinal(Integer script, Integer ordinal) {
        return repository.fetchByScriptOrdinalAndType(script, ordinal,"WORD");
    }

    @Override
    public Optional<Payload> fetchByScriptAndValue(Integer script, String value) {
        return repository.fetchByScriptValueAndType(script, value,"WORD");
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
