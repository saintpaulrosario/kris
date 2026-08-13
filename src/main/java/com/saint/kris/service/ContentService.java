package com.saint.kris.service;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class ContentService extends ContentFacade<Text,Content, ContentDao>{
    private final ContentRepository repository;

    @Override
    public Optional<Content> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Optional<Content> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<ContentDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Optional<ContentDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Page<ContentDao> fetchAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<ContentDao> result = repository.findAllProjectedBy(pageable);
        return result;

    }

    @Override
    public Optional<Content> fetchOrdinalAndScript(Integer ordinal, Integer script) {
        return Optional.empty();
    }

    @Override
    public Collection<ContentDao> fetchAllByTextAndLanguages(UUID sku, List<UUID> languages) {
        return repository.findAllProjectedByText_SkuAndLanguages_SkuIn(sku,languages);
    }

    @Override
    public Content add(Text text, Integer language, Integer dialect, String payload) {
        return null;
    }

    @Override
    public Content update(Text text, Integer rank, Integer language, Integer dialect) {
        return null;
    }

    public Collection<ContentDao> fetchByText(UUID sku) {
        return repository.findAllProjectedByText_sku(sku);
    }


}
