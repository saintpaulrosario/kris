package com.saint.kris.service;

import com.saint.kris.dao.TranslationContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TranslationContentRepositoryFacade;
import com.saint.kris.repository.facade.ContentRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.ContentServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class TranslationContentService extends ContentServiceFacade<TranslationContent, TranslationContentDao> {
    private final TranslationPayloadService translationPayloadService;
    private final TranslationContentRepositoryFacade repository;
    private final LanguageService languageService;
    private final BaseService services;

    public TranslationContentService(ContentRepositoryFacade<TranslationContent, TranslationContentDao> repository,
                                     BaseService services, TranslationPayloadService translationPayloadService,
                                     TranslationContentRepositoryFacade repository1, LanguageService languageService,
                                     BaseService services1) {
        super(repository, services);
        this.translationPayloadService = translationPayloadService;
        this.repository = repository1;
        this.languageService = languageService;
        this.services = services1;
    }


    @Override
    public TranslationContent add(Text text, String payload) {

        TranslationContent content = fetchByText(text)
                .orElseGet(()-> repository.save(TranslationContent.builder()
                                .ordinal(text.getOrdinal())
                                .text(text)
                        .build()));
        translationPayloadService.add(content,payload);
        return content;
    }




    @Override
    public TranslationContent update(Integer ordinal, String text, Integer script, Integer language, Integer dialect) {
        Translation translation = services.getTranslationService().fetchEntity(ordinal).orElseThrow();
        Script scriptEntity = services.getScriptService().fetchEntity(script).orElseThrow();
        TranslationText translationText = services.getTranslationTextService()
                .fetchByWordAndScript(translation,scriptEntity).orElseThrow();

        TranslationContent content = fetchByText(translationText).orElseThrow();
        Language languageEntity = languageService.fetchEntity(language).orElseThrow();
        if(!content.getLanguages().contains(languageEntity)){
            content.getLanguages().add(languageEntity);
            content = repository.save(content);
        }
        translationPayloadService.update(content,  text, dialect);
        return content;
    }

}
