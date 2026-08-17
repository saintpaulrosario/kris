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
import org.springframework.util.ObjectUtils;

import java.util.*;

@RequiredArgsConstructor
@Service
public class ContentService extends ContentFacade<Text,Content, ContentDao>{
    private final ContentRepository repository;
    private final BaseService services;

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
    public Collection<ContentDao> fetch(Collection<UUID> identifiers) {
        return repository.findAllProjectedBySkuIn(identifiers);
    }

    @Override
    public Collection<ContentDao> fetch(Collection<UUID> identifiers, Set<UUID> languages) {
        return repository.findAllProjectedBySkuInAndLanguages_skuIn(identifiers,languages);
    }

    @Override
    public Collection<ContentDao> fetchBySkuAndScripts(Collection<UUID> identifiers, Set<UUID> scripts) {
        return repository.findAllProjectedBySkuInAndText_ScriptSkuIn(identifiers,scripts);
    }

    @Override
    public Collection<ContentDao> fetchBySkuAndLanguages(Collection<UUID> identifiers, Set<UUID> languages) {
        return repository.findAllProjectedBySkuInAndLanguages_skuIn(identifiers,languages);
    }

    @Override
    public Collection<ContentDao> fetchBySkuScriptsAndLanguages(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages) {
        return repository.findAllProjectedBySkuInAndLanguages_skuInAndText_ScriptIn(identifiers,languages,scripts);
    }

    @Override
    public Collection<ContentDao> fetchAll() {
        return repository.findAllProjectedBy();
    }

    @Override
    public Optional<Content> fetchByText(Text text) {
        return repository.findByText(text);
    }

    @Override
    public Content add(Text text, Integer language, Integer dialect, String payload) {
        Content content = fetchByText(text).orElse(Content.builder()
                        .ordinal(text.getOrdinal())
                        .text(text)
                .build());

        Language languageEntity = ObjectUtils.isEmpty(language)? null: services.getLanguageService().fetchEntity(language).orElseThrow();

        if((ObjectUtils.isEmpty(language) || content.getLanguages().contains(languageEntity))){
            content.getLanguages().add(languageEntity);
        }
        content =  repository.save(content);

        services.getPayloadService().add(content,dialect,payload);

        return content;
    }

    @Override
    public Content update(Text text, Integer rank, Integer language, Integer dialect) {
        return null;
    }

}
