//package com.saint.kris.service;
//
//import com.saint.kris.dao.DefinitionPayloadDao;
//import com.saint.kris.entity.*;
//import lombok.NonNull;
//import org.springframework.stereotype.Service;
//
//import java.util.Collection;
//import java.util.List;
//import java.util.Optional;
//import java.util.UUID;
//
//@Service
//public class DefinitionPayloadService extends PayloadFacade<Definition,DefinitionPayload, DefinitionPayloadDao>{
//    private final DefinitionPayloadRepository repository;
//
//    public DefinitionPayloadService(DefinitionPayloadRepository repository) {
//        this.repository = repository;
//    }
//
//    @Override
//    public DefinitionPayload add(@NonNull Definition word, @NonNull Word script, Word language, Word dialect, Text text, Content content, Integer row, String value, Integer rank, Integer root) {
//        DefinitionPayload payload = findByOrdinalRankScriptLanguageAndDialect(word.getOrdinal(),rank, script.getOrdinal(), language.getOrdinal(),dialect.getOrdinal())
//                .orElse(DefinitionPayload.builder()
//                        .content(content)
//                        .value(value)
//                        .script(script)
//                        .word(word)
//                        .text(text)
//                        .build());
//
//        //payload.getLanguages().add(language);
//        //payload.getDialects().add(dialect);
//        payload = repository.save(payload);
//        return payload;
//    }
//
//    @Override
//    public Optional<DefinitionPayload> findByOrdinalRankScriptLanguageAndDialect(Integer ordinal, Integer rank, Integer script, Integer language, Integer dialect) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Optional<DefinitionPayload> fetchEntity(UUID sku) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Optional<DefinitionPayload> fetchEntity(Integer ordinal) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Optional<DefinitionPayloadDao> fetch(UUID sku) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Optional<DefinitionPayloadDao> fetch(Integer ordinal) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Collection<DefinitionPayloadDao> fetchAll() {
//        return List.of();
//    }
//
//    @Override
//    public Optional<DefinitionPayload> fetchByOrdinalRankLanguageAndDialect(Integer word, Integer wordRank, Integer language, Integer dialect) {
//        return Optional.empty();
//    }
//
//    @Override
//    public DefinitionPayload add(Integer ordinal, Integer rank, Integer soundOrdinal, Integer soundRank, Integer dialect) {
//        return null;
//    }
//
//    @Override
//    public Optional<DefinitionPayload> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect) {
//        return Optional.empty();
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
