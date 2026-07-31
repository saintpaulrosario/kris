package com.saint.kris.service;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.repository.WordRepository;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PagedModel;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class WordService extends WordFacade<Word,WordDao> {
    private final WordRepository repository;
    private final WordTextService wordTextService;
    private final ScriptService scriptService;

    @Override
    public Word add(Integer ordinal,Integer script, String payload) {
        Script scriptEntity = scriptService.fetchEntity(script)
                .orElseGet(()-> scriptService.add(script,script,payload));
        Word entity = fetchEntity(ordinal).orElseGet(()-> repository.save(Word.builder()
                .ordinal(ordinal).build()));

        WordText text  = wordTextService.add(entity,scriptEntity,payload);
        entity.getTexts().add(text);
        return entity;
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
    public Optional<Word> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Word> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public PagedModel<WordDao> fetchAll(Integer page, Integer size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<WordDao> result = repository.findAllProjectedBy(pageable);
        return new PagedModel<>(result);
    }

}
