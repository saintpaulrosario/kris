//package com.saint.kris.service;
//
//import com.saint.kris.dao.ExamplePayloadDao;
//import com.saint.kris.dao.SoundDao;
//import com.saint.kris.entity.*;
//import jakarta.persistence.PersistenceException;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//
//import java.util.Collection;
//import java.util.Optional;
//import java.util.UUID;
//
//@Service
//@Slf4j
//@RequiredArgsConstructor
//public class ExamplePayloadService extends  PayloadFacade<Example,ExamplePayload, ExamplePayloadDao>{
//    private final ExamplePayloadRepository repository;
//    private final MediumFacade<Sound, SoundDao> soundService;
//
//
//
//
//    @Override
//    public ExamplePayload add(Example example, Word script, Word language, Word dialect, Text text, Content content, Integer row, String value, Integer rank, Integer root) {
//
//        try {
//            ExamplePayload payload = fetchByOrdinalRankTypeScriptAndLanguage(example.getOrdinal(),rank, script.getOrdinal(),language.getOrdinal())
//                    .orElse(ExamplePayload.builder()
//                            .ordinal(example.getOrdinal())
//                            .rank(rank)
//                            .word(example)
//                            .script(script)
//                            .text(text)
//                            .content(content)
//                            .value(value)
//                            .build());
//
//            payload.getLanguages().add(language);
//            payload.getDialects().add(dialect);
//            payload = repository.save(payload);
//            return payload;
//        } catch (PersistenceException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    private Optional<ExamplePayload> fetchByOrdinalRankTypeScriptAndLanguage(Integer ordinal, Integer rank, Integer script,Integer language) {
//        return repository.fetchByOrdinalRankTypeScriptAndLanguage(ordinal,rank,"WORD",script,language);
//    }
//
//    private Optional<ExamplePayload> fetchByOrdinalRankScript(Integer ordinal, Integer rank, Integer script) {
//        //return repository.findByOrdinalRankScriptAndType(ordinal,rank,script,"EXAMPLE");
//        return null;
//    }
//
//
//    @Override
//    public Optional<ExamplePayload> findByOrdinalRankScriptLanguageAndDialect(Integer ordinal, Integer rank, Integer script, Integer language, Integer dialect) {
//        //return repository.findByOrdinalRankScriptLanguageDialectAndType(ordinal,rank,script,language,dialect,"EXAMPLE");
//        return null;
//    }
//
//    @Override
//    public Optional<ExamplePayload> fetchEntity(UUID sku) {
//        return repository.findBySkuAndType(sku,"EXAMPLE");
//    }
//
//    @Override
//    public Optional<ExamplePayload> fetchEntity(Integer ordinal) {
//        return repository.findByOrdinalAndType(ordinal,"EXAMPLE");
//    }
//
//    @Override
//    public Optional<ExamplePayloadDao> fetch(UUID sku) {
//        return  repository.findProjectedBySkuAndType(sku,"EXAMPLE");
//    }
//
//    @Override
//    public Optional<ExamplePayloadDao> fetch(Integer ordinal) {
//        return  repository.findProjectedByOrdinalAndType(ordinal,"EXAMPLE");
//    }
//
//    @Override
//    public Collection<ExamplePayloadDao> fetchAll() {
//        return repository.findAllProjectedByType("EXAMPLE");
//    }
//
//    @Override
//    public Optional<ExamplePayload> fetchByOrdinalRankLanguageAndDialect(Integer word, Integer wordRank, Integer language, Integer dialect) {
//        return Optional.empty();
//    }
//
//
//    @Override
//    public ExamplePayload add(Integer ordinal, Integer rank, Integer soundOrdinal, Integer soundRank, Integer dialect) {
//        ExamplePayload payload = fetchByOrdinalRankAndDialect(ordinal,rank,dialect).orElseThrow();
//        Optional<Sound> payloadSound = payload.getSounds().stream()
//                .filter(sound -> soundOrdinal.equals(sound.getOrdinal())&&
//                        soundRank.equals(soundOrdinal) &&
//                        sound.getDialects().stream()
//                                .map(Identifier::getOrdinal).toList().contains(dialect)).findAny();
//
//        if(payloadSound.isEmpty()){
//            Sound sound = soundService.fetchByOrdinalRankAndDialect(ordinal,rank,dialect).orElseThrow();
//
//            payload.getSounds().add(sound);
//            return repository.save(payload);
//        }
//        return payload;
//    }
//
//    @Override
//    public Optional<ExamplePayload> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect) {
//        //return repository.fetchByOrdinalRankDialectAndType(ordinal,rank,dialect,"EXAMPLE");
//        return null;
//    }
//
//    @Override
//    public Optional<Payload> fetchByScriptandOrdinal(Integer script, Integer ordinal) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Optional<Payload> fetchByScriptAndValue(Integer script, String value) {
//        return Optional.empty();
//    }
//}
