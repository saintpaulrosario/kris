//package com.saint.kris.service;
//
//import com.saint.kris.dao.DefinitionContentDao;
//import com.saint.kris.entity.Definition;
//import com.saint.kris.entity.Text;
//import com.saint.kris.entity.Word;
//import org.springframework.stereotype.Service;
//
//import java.util.Collection;
//import java.util.List;
//import java.util.Optional;
//import java.util.UUID;
//
//@Service
//public class DefinitionContentService extends ContentFacade<Definition,DefinitionContent, DefinitionContentDao>{
//    private final DefinitionContentRepository repository;
//    public DefinitionContentService(BaseService services, DefinitionContentRepository repository) {
//        super(services);
//        this.repository = repository;
//    }
//
//    @Override
//    Optional<DefinitionContent> fetchByOrdinalScriptAndLanguage(Integer ordinal, Integer script, Integer language) {
//        return Optional.empty();
//    }
//
//    @Override
//    DefinitionContent add(Definition word, Word script, Word language, Word dialect, Text text, Integer row, String body, Integer rank, Integer root) {
//        DefinitionContent content = fetchByOrdinalScriptAndLanguage(word.getOrdinal(),script.getOrdinal(),language.getOrdinal())
//                .orElseGet(()-> repository.save(DefinitionContent.builder()
//                                .ordinal(word.getOrdinal())
//                                .script(script)
//                                .language(language)
//                                .word(word)
//                        .build()));
//
//        return content;
//    }
//
//    @Override
//    public Optional<DefinitionContent> fetchByOrdinalAndScript(Integer ordinal, Integer script) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Optional<DefinitionContent> fetchEntity(UUID sku) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Optional<DefinitionContent> fetchEntity(Integer ordinal) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Optional<DefinitionContentDao> fetch(UUID sku) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Optional<DefinitionContentDao> fetch(Integer ordinal) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Collection<DefinitionContentDao> fetchAll() {
//        return List.of();
//    }
//}
