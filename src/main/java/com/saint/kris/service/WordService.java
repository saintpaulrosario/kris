package com.saint.kris.service;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import com.saint.kris.repository.WordRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.*;

import static com.saint.kris.model.Types.*;

@Service
@Slf4j
public class WordService extends WordFacade<Word,WordDao> {
    private final WordRepository repository;

    public WordService(BaseService services, WordRepository wordRepository) {
        super(services);
        this.repository = wordRepository;
    }

    @Override
    public Word add(Integer row, Integer ordinal, Integer script, Integer language, Integer dialect,
                    Integer rank, String payload, Integer root, Types type) {
        try {
            log.info("Adding word with ordinal={}, scriptOrdinal={}, languageOrdinal={}, dialectOrdinal={}, rowNum={}, payload={}", ordinal, script, language, dialect, row, payload);

            Word scriptEntity;
            Word languageEntity;
            Word dialectEntity;
            Word wordEntity = null;

           switch (type){
               case SCRIPT -> {
                   scriptEntity = fetchEntityByType(ordinal, SCRIPT).orElseGet(()-> repository.save(Word.builder()
                           .ordinal(ordinal)
                                   .types(Set.of(SCRIPT))
                           .build()));


                   wordEntity = scriptEntity;

                   getServices().getTextService().add(wordEntity,scriptEntity,null,null,row,payload,rank,root,type);
               }
               case LANGUAGE -> {
                   // find it as script or a language
                   scriptEntity = fetchEntityByType(script, SCRIPT).orElseThrow(()-> new RuntimeException("script not found"));


                   languageEntity = fetchEntityByType(language,Set.of(SCRIPT, LANGUAGE)).orElse(Word.builder()
                           .ordinal(language)
                           .build());

                   languageEntity.getTypes().add(LANGUAGE);
                   languageEntity = repository.save(languageEntity);

                   wordEntity = languageEntity;

                   getServices().getTextService().add(languageEntity,scriptEntity,languageEntity,null,row,payload,rank,root,type);
               }
               case DIALECT -> {
                   scriptEntity = fetchEntityByType(script, Set.of(SCRIPT)).orElseThrow(()-> new RuntimeException("script not found"));
                   languageEntity = fetchEntityByType(language, LANGUAGE).orElseThrow(()-> new RuntimeException("language not found"));

                   dialectEntity = fetchEntityByType(dialect, Set.of(SCRIPT,LANGUAGE,DIALECT)).orElseGet(()-> repository.save(Word.builder()
                           .ordinal(dialect)
                           .types(Set.of(DIALECT))
                           .build()));

                   wordEntity = dialectEntity;

                   getServices().getTextService().add(wordEntity,scriptEntity,languageEntity,dialectEntity,row,payload,rank,root,type);
               }
               default -> {
                   scriptEntity = fetchEntityByType(script, SCRIPT).orElseThrow(()-> new RuntimeException("script not found"));
                   languageEntity = fetchEntityByType(language, LANGUAGE).orElseThrow(()-> new RuntimeException("language not found"));
                   dialectEntity = fetchEntityByType(dialect, DIALECT).orElseThrow(()-> new RuntimeException("dialect not found"));

                   wordEntity = fetchEntity(ordinal).orElseGet(()-> repository.save(Word.builder()
                           .ordinal(ordinal)
                           .build()));

                   getServices().getTextService().add(wordEntity,scriptEntity,languageEntity,dialectEntity,row,payload,rank,root,type);
               }
           }

            return wordEntity;
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<WordDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Optional<WordDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Collection<WordDao> fetchAll() {
        return repository.findAllProjectedBy();
    }

    @Override
    public Optional<Word> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Word> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    public Optional<Word> fetchEntityByType(Integer ordinal, Collection<Types> types) {
        return repository.findByOrdinalAndTypesIn(ordinal,types);
    }

    public Optional<Word> fetchEntityByType(Integer ordinal, Types type) {
        return repository.findByOrdinalAndTypesIn(ordinal,Set.of(type));
    }


    public Page<WordDao> retrieveAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        return repository.findAllProjectedBy(pageable);

    }

}
