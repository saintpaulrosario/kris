package com.saint.kris.service.facade;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.facade.ContentRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.*;

@RequiredArgsConstructor
@Service
public  abstract class ContentServiceFacade<E extends  Content, D extends ContentDao>{
    private final ContentRepositoryFacade<E,D> repository;
    private final BaseService services;

    public Optional<E> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    public Optional<E> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    public Optional<D> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    public Optional<D> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    public Page<D> fetchAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<D> result = repository.findAllProjectedBy(pageable);
        return result;

    }

    public Optional<E> fetchOrdinalAndScript(Integer ordinal, Integer script) {
        return Optional.empty();
    }

    public Collection<D> fetch(Collection<UUID> identifiers) {
        return repository.findAllProjectedBySkuIn(identifiers);
    }

    public Collection<D> fetch(Collection<UUID> identifiers, Set<UUID> languages) {
        return repository.findAllProjectedBySkuInAndLanguages_skuIn(identifiers,languages);
    }


    public Collection<D> fetchBySkuAndScripts(Collection<UUID> identifiers, Set<UUID> scripts) {
        return repository.findAllProjectedBySkuInAndText_ScriptSkuIn(identifiers,scripts);
    }

    public Collection<D> fetchBySkuAndLanguages(Collection<UUID> identifiers, Set<UUID> languages) {
        return repository.findAllProjectedBySkuInAndLanguages_skuIn(identifiers,languages);
    }


    public Collection<D> fetchBySkuScriptsAndLanguages(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages) {
        return repository.findAllProjectedBySkuInAndLanguages_skuInAndText_ScriptIn(identifiers,languages,scripts);
    }

    public Collection<D> fetchAll() {
        return repository.findAllProjectedBy();
    }

    public Optional<E> fetchByText(Text text) {
        return repository.findByText(text);
    }


    public abstract E add(Text text, String payload);

    public Content update(Integer ordinal, String text, Integer script, Integer language, Integer dialect) {
        //Content content = fetchByText(null);
        return null;
    }

}
