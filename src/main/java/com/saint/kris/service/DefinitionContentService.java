package com.saint.kris.service;

import com.saint.kris.dao.DefinitionContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.DefinitionContentRepositoryFacade;
import com.saint.kris.repository.facade.ContentRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.ContentServiceFacade;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DefinitionContentService extends ContentServiceFacade<DefinitionContent, DefinitionContentDao> {
    private final DefinitionContentRepositoryFacade repository;
    private final DefinitionPayloadService payloadService;
    private final BaseService services;

    public DefinitionContentService(ContentRepositoryFacade<DefinitionContent, DefinitionContentDao> repository, BaseService services, DefinitionContentRepositoryFacade repository1, DefinitionPayloadService payloadService, BaseService services1) {
        super(repository, services);
        this.repository = repository1;
        this.payloadService = payloadService;
        this.services = services1;
    }


    @Override
    public DefinitionContent add(Text text, String payload) {
        DefinitionContent content = fetchByText(text).orElseGet(()-> repository.save(DefinitionContent.builder()
                .ordinal(text.getOrdinal())
                .text(text)
                .build() ));

        payloadService.add(content,payload);
        return content;
    }

    @Override
    public DefinitionContent update(Integer ordinal, String text, Integer script, Integer language, Integer dialect) {
        Definition definition = services.getDefinitionService().fetchEntity(ordinal).orElseThrow();
        //Text textEntity = services.d

        DefinitionContent content = fetchByText(null).orElseThrow();
        Language languageEntity = services.getLanguageService().fetchEntity(language).orElseThrow();


        if(!content.getLanguages().contains(languageEntity)){
            content.getLanguages().add(languageEntity);
            content = repository.save(content);
        }

        return content;
    }

    @Override
    public Optional<DefinitionContent> fetchEntity(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Optional<DefinitionContent> fetchEntity(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<DefinitionContentDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Optional<DefinitionContentDao> fetch(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Page<DefinitionContentDao> fetchAll(Integer page, Integer size) {
        return null;
    }

    @Override
    public Optional<DefinitionContent> fetchOrdinalAndScript(Integer ordinal, Integer script) {
        return Optional.empty();
    }

    @Override
    public Collection<DefinitionContentDao> fetch(Collection<UUID> identifiers) {
        return List.of();
    }

    @Override
    public Collection<DefinitionContentDao> fetch(Collection<UUID> identifiers, Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<DefinitionContentDao> fetchBySkuAndScripts(Collection<UUID> identifiers, Set<UUID> scripts) {
        return List.of();
    }

    @Override
    public Collection<DefinitionContentDao> fetchBySkuAndLanguages(Collection<UUID> identifiers, Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<DefinitionContentDao> fetchBySkuScriptsAndLanguages(Collection<UUID> identifiers, Set<UUID> scripts, Set<UUID> languages) {
        return List.of();
    }

    @Override
    public Collection<DefinitionContentDao> fetchAll() {
        return List.of();
    }

    @Override
    public Optional<DefinitionContent> fetchByText(Text text) {
        return repository.findByText(text);
    }
}
