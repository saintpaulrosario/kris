//package com.saint.kris.service;
//
//import com.saint.kris.dao.DefinitionContentDao;
//import com.saint.kris.dao.DefinitionDao;
//import com.saint.kris.dao.DefinitionTextDao;
//import com.saint.kris.entity.*;
//import com.saint.kris.repository.DefinitionTextRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.Collection;
//import java.util.List;
//import java.util.Optional;
//import java.util.UUID;
//
//@Service
//public class DefinitionTextService extends TextFacade<Definition,DefinitionText, DefinitionTextDao>{
//    private final DefinitionTextRepository repository;
//    private final ContentFacade<Definition,DefinitionContent, DefinitionContentDao> contentFacade;
//    public DefinitionTextService(BaseService services, DefinitionTextRepository repository, ContentFacade<Definition, DefinitionContent, DefinitionContentDao> contentFacade) {
//        super(services);
//        this.repository = repository;
//        this.contentFacade = contentFacade;
//    }
//
//    @Override
//    public DefinitionText add(Definition word, Script script, Language language, Dialect dialect, Integer row, String payload, Integer rank, Integer root) {
//        DefinitionText text = fetchByOrdinalAndScript(word.getOrdinal(),script.getOrdinal())
//                .orElseGet(()-> repository.save(DefinitionText.builder()
//                                .ordinal(word.getOrdinal())
//                                .script(script)
//                        .build()));
//
//        contentFacade.add(word,script,language,dialect,text, row, payload,rank,root);
//        return text;
//    }
//
//    @Override
//    public Optional<DefinitionTextDao> fetch(Integer ordinal) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Optional<DefinitionTextDao> fetch(UUID sku) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Optional<DefinitionText> fetchEntity(Integer ordinal) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Optional<DefinitionText> fetchEntity(UUID sku) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Optional<DefinitionText> fetchByOrdinalAndScript(Integer ordinal, Integer script) {
//        return repository.fetchByOrdinalAndScript(ordinal,script);
//    }
//
//    @Override
//    public Collection<DefinitionTextDao> fetchAll() {
//        return List.of();
//    }
//
//}
