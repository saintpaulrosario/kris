package com.saint.kris.service;

import com.saint.kris.dao.ExamplePayloadDao;
import com.saint.kris.dao.SoundDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ExamplePayloadRepository;
import jakarta.persistence.PersistenceException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class ExamplePayloadService extends  PayloadFacade<ExamplePayload, ExamplePayloadDao>{
    private final ExamplePayloadRepository repository;
    private final MediumFacade<Sound, SoundDao> soundService;

    public ExamplePayloadService(BaseService services, ExamplePayloadRepository repository, MediumFacade<Sound, SoundDao> soundService) {
        super(services);
        this.repository = repository;
        this.soundService = soundService;
    }


    @Override
    public ExamplePayload add(Word word,Word script, Text text, Content content, String payload) {

        try {
//            ExamplePayload payload = fetchByOrdinalAndScript(word.getOrdinal(), script.getOrdinal())
//                    .orElseGet(()-> repository.save(ExamplePayload.builder()
//                            .ordinal(word.getOrdinal())
//                                    .rank(rank)
//                            .word(word)
//                            .script(script)
//                            .text(text)
//                            .content(content)
//                            .build()));
//
//            return payload;
            return null;
        } catch (PersistenceException e) {
            throw new RuntimeException(e);
        }
    }

    private Optional<ExamplePayload> fetchByOrdinalRankScript(Integer ordinal, Integer rank, Integer script) {
        return repository.findByOrdinalRankScriptAndType(ordinal,rank,script,"EXAMPLE");
    }

    private Optional<ExamplePayload> fetchByOrdinalAndScript(Integer ordinal, Integer script) {
        return repository.findByOrdinalScriptAndType(ordinal,script,"EXAMPLE");
    }

    @Override
    public Optional<ExamplePayload> findByOrdinalRankScriptLanguageAndDialect(Integer ordinal, Integer rank, Integer script, Integer language, Integer dialect) {
        return repository.findByOrdinalRankScriptLanguageDialectAndType(ordinal,rank,script,language,dialect,"EXAMPLE");
    }

    @Override
    public Optional<ExamplePayload> fetchEntity(UUID sku) {
        return repository.findBySkuAndType(sku,"EXAMPLE");
    }

    @Override
    public Optional<ExamplePayload> fetchEntity(Integer ordinal) {
        return repository.findByOrdinalAndType(ordinal,"EXAMPLE");
    }

    @Override
    public Optional<ExamplePayloadDao> fetch(UUID sku) {
        return  repository.findProjectedBySkuAndType(sku,"EXAMPLE");
    }

    @Override
    public Optional<ExamplePayloadDao> fetch(Integer ordinal) {
        return  repository.findProjectedByOrdinalAndType(ordinal,"EXAMPLE");
    }

    @Override
    public Collection<ExamplePayloadDao> fetchAll() {
        return repository.findAllProjectedByType("EXAMPLE");
    }

    @Override
    public Optional<ExamplePayload> fetchByOrdinalRankLanguageAndDialect(Integer word, Integer wordRank, Integer language, Integer dialect) {
        return Optional.empty();
    }


    @Override
    public ExamplePayload add(Integer ordinal, Integer rank, Integer soundOrdinal, Integer soundRank, Integer dialect) {
        ExamplePayload payload = fetchByOrdinalRankAndDialect(ordinal,rank,dialect).orElseThrow();
        Optional<Sound> payloadSound = payload.getSounds().stream()
                .filter(sound -> soundOrdinal.equals(sound.getOrdinal())&&
                        soundRank.equals(soundOrdinal) &&
                        sound.getDialects().stream()
                                .map(Identifier::getOrdinal).toList().contains(dialect)).findAny();

        if(payloadSound.isEmpty()){
            Sound sound = soundService.fetchByOrdinalRankAndDialect(ordinal,rank,dialect).orElseThrow();

            payload.getSounds().add(sound);
            return repository.save(payload);
        }
        return payload;
    }

    @Override
    public Optional<ExamplePayload> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect) {
        return repository.fetchByOrdinalRankDialectAndType(ordinal,rank,dialect,"EXAMPLE");
    }

    @Override
    public Optional<Payload> fetchByScriptandOrdinal(Integer script, Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public ExamplePayload add(Word word, Word script, Text textEntity, String text) {
        return null;
    }

    @Override
    public Optional<ExamplePayload> fetchByOrdinalRankAndScript(Integer ordinal, Integer rank, Integer script) {
        return Optional.empty();
    }

}
