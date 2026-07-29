//package com.saint.kris.service;
//
//import com.saint.kris.dao.ExampleContentDao;
//import com.saint.kris.dao.ExampleDao;
//import com.saint.kris.entity.*;
//import com.saint.kris.model.Types;
//import com.saint.kris.repository.ContentRepository;
//import com.saint.kris.repository.ExampleContentRepository;
//import jakarta.persistence.PersistenceException;
//import jakarta.validation.constraints.Positive;
//import org.springframework.stereotype.Service;
//
//import java.util.Collection;
//import java.util.List;
//import java.util.Optional;
//import java.util.UUID;
//
//@Service
//public class ExampleContentService extends ContentFacade<Example,ExampleContent, ExampleContentDao> {
//    private final ExampleContentRepository repository;
//
//    public ExampleContentService(BaseService services, ExampleContentRepository repository) {
//        super(services);
//        this.repository = repository;
//    }
//
//
//    @Override
//   public ExampleContent add(Example word, Word script, Word language, Word dialect, Text text, Integer row, String body, Integer rank, Integer root) {
//        try {
//            ExampleContent content = fetchByOrdinalAndScript(word.getOrdinal(),script.getOrdinal())
//                    .orElseGet(()-> repository.save(ExampleContent.builder()
//                            .ordinal(text.getOrdinal())
//                            .language(language)
//                            .text(text)
//                            .script(script)
//                            .word(word)
//                            .build()));
//
//             getServices().getExamplePayloadService().add(word,script,language,dialect,text,content,row,body,rank,root);
//            return content;
//        } catch (PersistenceException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//
//    @Override
//    public Optional<ExampleContent> fetchByOrdinalAndScript(Integer ordinal, Integer script) {
//        return repository.findByOrdinalScriptAndType(ordinal,script,"EXAMPLE");
//    }
//
//    @Override
//    public Optional<ExampleContent> fetchEntity(UUID sku) {
//        return repository.findBySkuAndType(sku,"EXAMPLE");
//    }
//
//    @Override
//    public Optional<ExampleContent> fetchEntity(Integer ordinal) {
//        return repository.findByOrdinalAndType(ordinal,"EXAMPLE");
//    }
//
//    @Override
//    public Optional<ExampleContentDao> fetch(UUID sku) {
//        return repository.findProjectedBySkuAndType(sku,"EXAMPLE");
//    }
//
//    @Override
//    public Optional<ExampleContentDao> fetch(Integer ordinal) {
//        return repository.findProjectedByOrdinalAndType(ordinal,"EXAMPLE");
//    }
//
//    @Override
//    public Collection<ExampleContentDao> fetchAll() {
//        return repository.findAllProjectedByType("EXAMPLE");
//    }
//
//    @Override
//    public Optional<ExampleContent> fetchByOrdinalScriptAndLanguage(Integer ordinal, Integer script, Integer language) {
//        return repository.findByOrdinalScriptLanguageAndType(ordinal,script,language,"EXAMPLE");
//    }
//
//}
