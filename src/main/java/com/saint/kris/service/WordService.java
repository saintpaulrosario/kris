package com.saint.kris.service;

import com.saint.kris.dao.DefinitionDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WordService extends WordFacade<Word, WordDao> {
    private final WordRepository repository;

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
    public Word add(Integer ordinal, Integer script, String payload) {
        return null;
    }

    @Override
    public Word update(Integer ordinal1, Integer ordinal2) {
        return null;
    }

    @Override
    public Word addImage(Integer ordinal, Integer image) {
        return null;
    }

    @Override
    public Page<WordDao> fetchAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<WordDao> result = repository.findAllProjectedBy(pageable);

        return result;
    }

    @Override
    public Collection<WordDao> fetch(List<UUID> identifiers) {
        return List.of();
    }

    @Override
    public Page<DefinitionDao> fetchByIdentifierSkusAndScripts(List<UUID> skus, List<UUID> scripts, Integer page, Integer size) {
        return null;
    }

    @Override
    public Page<DefinitionDao> fetchAllByIdentifierSkus(List<UUID> skus) {
        return null;
    }

    @Override
    public Page<WordDao> fetchAll(Integer page, Integer size, List<UUID> scripts) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<WordDao> result = repository.findAllProjectedByTexts_Script_SkuIn(pageable,scripts);

        return result;
    }

}
