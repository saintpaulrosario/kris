package com.saint.kris.service;

import com.saint.kris.dao.DefinitionContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.DefinitionContentRepository;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.ContentServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class DefinitionContentService extends ContentServiceFacade<DefinitionContent, DefinitionContentDao> {
    private final DefinitionContentRepository repository;
    private final DefinitionPayloadService payloadService;
    private final BaseService services;

    public DefinitionContentService(BaseService services, DefinitionContentRepository repository,
                                    DefinitionPayloadService payloadService, BaseService services1) {
        super(repository, services);
        this.repository = repository;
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
    public DefinitionContent update(Integer row, Integer ordinal, String text, Integer script, Integer language, Integer dialect) {
        Definition definition = services.getDefinitionService().fetchEntity(ordinal).orElseThrow();
        Script scriptEntity = services.getScriptService().fetchEntity(script).orElseThrow();
        Text textEntity = services.getDefinitionTextService().fetchByWordAndScript(definition,scriptEntity).orElseThrow();
        DefinitionContent content = fetchByText(textEntity).orElseThrow();
        Language languageEntity = services.getLanguageService().fetchEntity(language).orElseThrow();

        if(!content.getLanguages().contains(languageEntity)){
            content.getLanguages().add(languageEntity);
            content = repository.save(content);
        }

        payloadService.update(row,content,text,languageEntity, dialect);
        return content;
    }
}
