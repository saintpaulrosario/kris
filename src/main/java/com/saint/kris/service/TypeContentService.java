package com.saint.kris.service;

import com.saint.kris.dao.TypeContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TypeContentRepository;
import com.saint.kris.repository.facade.ContentRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.ContentServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class TypeContentService extends ContentServiceFacade<TypeContent, TypeContentDao> {
    private final TypeContentRepository repository;
    private final TypePayloadService payloadService;
  // private final TypeTextService textService;

    public TypeContentService(BaseService services,
                              TypeContentRepository repository,
                              TypePayloadService payloadService) {
        super(repository, services);
        this.repository = repository;
        this.payloadService = payloadService;
    }

    @Override
    public TypeContent add(Text text, String payload) {
        TypeContent content = fetchByText(text)
                .orElseGet(()-> repository.save(repository.save(TypeContent.builder()
                        .ordinal(text.getOrdinal())
                        .text(text)
                        .build())));
        payloadService.add(content,payload);
        return content;
    }

    @Override
    public TypeContent update(Integer row, Integer ordinal, String text, Integer script, Integer language, Integer dialect) {
        Type type = getServices().getTypeService().fetchEntity(ordinal).orElseThrow();
        Script scriptEntity = getServices().getScriptService().fetchEntity(script).orElseThrow();
        Text textEntity = getServices().getTextService().fetchByWordAndScript(type,scriptEntity).orElseThrow();
        TypeContent content = fetchByText(textEntity).orElseThrow();
        Language languageEntity = getServices().getLanguageService().fetchEntity(language).orElseThrow();

        if(!content.getLanguages().contains(languageEntity)){
            content.getLanguages().add(languageEntity);
            content = repository.save(content);
        }

        payloadService.update(row,content,text, languageEntity,dialect);
        return content;
    }
}
