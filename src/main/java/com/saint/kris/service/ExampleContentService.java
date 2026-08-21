package com.saint.kris.service;

import com.saint.kris.dao.ExampleContentDao;
import com.saint.kris.dao.ExampleDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import com.saint.kris.repository.ContentRepository;
import jakarta.persistence.PersistenceException;
import jakarta.validation.constraints.Positive;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ExampleContentService extends ContentFacade<ExampleContent, ExampleContentDao> {
    @Override
    public ExampleContent add(Text text, String payload) {
        return null;
    }

    @Override
    public ExampleContent update(Integer ordinal, String text, Integer script, Integer language, Integer dialect) {
        return null;
    }

    @Override
    public Optional<ExampleContent> fetchEntity(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Optional<ExampleContent> fetchEntity(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<ExampleContentDao> fetch(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Optional<ExampleContentDao> fetch(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Page<ExampleContentDao> fetchAll(Integer page, Integer size) {
        return null;
    }

    @Override
    public Optional<ExampleContent> fetchOrdinalAndScript(Integer ordinal, Integer script) {
        return Optional.empty();
    }

    @Override
    public Collection<ExampleContentDao> fetch(Collection<UUID> identifiers) {
        return List.of();
    }

    @Override
    public Collection<ExampleContentDao> fetch(Collection<UUID> identifiers, Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<ExampleContentDao> fetchBySkuAndScripts(Collection<UUID> identifiers, Set<UUID> scripts) {
        return List.of();
    }

    @Override
    public Collection<ExampleContentDao> fetchBySkuAndLanguages(Collection<UUID> identifiers, Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<ExampleContentDao> fetchBySkuScriptsAndLanguages(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<ExampleContentDao> fetchAll() {
        return List.of();
    }

    @Override
    public Optional<ExampleContent> fetchByText(Text text) {
        return Optional.empty();
    }
}
