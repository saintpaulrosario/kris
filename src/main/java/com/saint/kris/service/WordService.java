package com.saint.kris.service;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.WordRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class WordService extends WordFacade {
    private final WordRepository repository;

    public WordService(BaseService services, WordRepository wordRepository) {
        super(services);
        this.repository = wordRepository;
    }

    @Override
    public Word add(Integer row, Integer ordinal, Integer script, Integer language, Integer dialect,
                    Integer rank, String payload,Integer root) {
        try {
            log.info("Adding word with ordinal={}, scriptOrdinal={}, languageOrdinal={}, dialectOrdinal={}, rowNum={}, payload={}", ordinal, script, language, dialect, row, payload);

            Word scriptEntity = null;
            Word languageEntity;
            Word dialectEntity;
            Word wordEntity = null;

            if( ObjectUtils.isEmpty(language) && ObjectUtils.isEmpty(dialect)){
                wordEntity =  fetchEntity(script).orElseGet(()-> repository.save(Word.builder()
                        .ordinal(script)
                        .build()));

                scriptEntity = wordEntity;
                languageEntity = scriptEntity;
                dialectEntity = scriptEntity;
            }
            else if(ObjectUtils.isEmpty(language)){
                scriptEntity  =  fetchEntity(script).orElseGet(()-> repository.save(Word.builder()
                        .ordinal(script)
                        .build()));

               languageEntity = scriptEntity;
               dialectEntity = scriptEntity;
            }else if(ObjectUtils.isEmpty(dialect)){
                languageEntity = fetchEntity(language).orElseGet(()-> repository.save(Word.builder()
                                .ordinal(language)
                        .build()));

                dialectEntity = languageEntity;

            }

            else{
                languageEntity = fetchEntity(language).orElseThrow();
                scriptEntity = fetchEntity(dialect).orElseThrow();
                dialectEntity = fetchEntity(script).orElseThrow();

                wordEntity = fetchEntity(ordinal).orElse(Word.builder()
                        .ordinal(ordinal)
                        .build());
            }

            wordEntity = repository.save(wordEntity);

            Text text = getServices().getTextService().add(wordEntity,scriptEntity,languageEntity,dialectEntity,row,payload,rank,root);
            wordEntity.getTexts().add(text);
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


    public Page<WordDao> retrieveAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        return repository.findAllProjectedBy(pageable);

    }

}
