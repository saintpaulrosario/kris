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


           switch (type){
               case SCRIPT -> {
                   scriptEntity = fetchEntityByType(ordinal, SCRIPT).orElseGet(()-> repository.save(Word.builder()
                           .ordinal(ordinal)
                                   .maya(Set.of(SCRIPT))
                           .build()));

                   getServices().getTextService().add(scriptEntity,scriptEntity,null,null,row,payload,rank,root,type);
                   return scriptEntity;
               }
               case LANGUAGE -> {
                   // find it as script or a language
                   scriptEntity = fetchEntityByType(script, SCRIPT).orElseThrow(()-> new RuntimeException("script not found"));


                   languageEntity = fetchEntityByType(ordinal,Set.of(SCRIPT, LANGUAGE)).orElse(Word.builder()
                           .ordinal(ordinal)
                           .build());

                   languageEntity.getMaya().add(LANGUAGE);
                   languageEntity = repository.save(languageEntity);

                  Text text = getServices().getTextService().add(languageEntity,scriptEntity,languageEntity,null,row,payload,rank,root,type);
                  languageEntity.getTexts().add(text);
                  return languageEntity;
               }
               case DIALECT -> {
                   scriptEntity = fetchEntityByType(script,SCRIPT).orElseThrow(()-> new RuntimeException("script not found"));
                   languageEntity = fetchEntityByType(language, LANGUAGE).orElseThrow(()-> new RuntimeException("language not found"));

                   dialectEntity = fetchEntityByType(ordinal,Set.of(SCRIPT,LANGUAGE,DIALECT)).orElse(Word.builder()
                           .ordinal(ordinal)
                           .build());

                   dialectEntity.getMaya().add(DIALECT);
                   dialectEntity = repository.save(dialectEntity);

                   getServices().getTextService().add(dialectEntity,scriptEntity,languageEntity,dialectEntity,row,payload,rank,root,type);
                   return  dialectEntity;
               }
               default -> {
                   scriptEntity = fetchEntityByType(script, SCRIPT).orElseThrow(()-> new RuntimeException("script not found"));
                   languageEntity = fetchEntityByType(language, LANGUAGE).orElseThrow(()-> new RuntimeException("language not found"));
                   dialectEntity = fetchEntityByType(dialect, DIALECT).orElseThrow(()-> new RuntimeException("dialect not found"));

                   Word wordEntity = fetchEntity(ordinal).orElseGet(()-> repository.save(Word.builder()
                           .ordinal(ordinal)
                           .build()));

                   getServices().getTextService().add(wordEntity,scriptEntity,languageEntity,dialectEntity,row,payload,rank,root,type);
                   return wordEntity;
               }
           }

        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<WordDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinalAndType(ordinal,"WORD");
    }

    @Override
    public Optional<WordDao> fetch(UUID sku) {
        return repository.findProjectedBySkuAndType(sku,"WORD");
    }

    @Override
    public Collection<WordDao> fetchAll() {
        return repository.findAllProjectedByType("WORD");
    }

    @Override
    public Page<WordDao> fetchAllByMaya(Types maya,Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        return repository.findAllProjectedByTypeAndMaya(pageable,"WORD",maya);
    }


    @Override
    public Optional<Word> fetchEntity(Integer ordinal) {
        return repository.findByOrdinalAndType(ordinal,"WORD");
    }

    @Override
    public Optional<Word> fetchEntity(UUID sku) {
        return repository.findBySkuAndType(sku,"WORD");
    }

    public Optional<Word> fetchEntityByType(Integer ordinal, Collection<Types> types) {
        return repository.findByOrdinalAndMaya(ordinal,types);
    }

    public Optional<Word> fetchEntityByType(Integer ordinal, Types type) {
        return repository.findByOrdinalAndMaya(ordinal,Set.of(type));
    }


    @Override
    public Page<WordDao> fetchAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        return repository.findAllProjectedByType(pageable,"WORD");

    }

    @Override
    public Collection<WordDao> fetchByWord(UUID sku) {
        return new ArrayList<>();
    }

    @Override
    public Example update(Example example, int ordinal, int script, int language, int dialect, int rank, Integer root) {
        return null;
    }

}
