package com.saint.kris.service;

import com.saint.kris.dao.ExampleContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ExampleContentRepository;
import com.saint.kris.repository.facade.ContentRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.ContentServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class ExampleContentService extends ContentServiceFacade<ExampleContent, ExampleContentDao> {
    private final ExampleContentRepository repository;
    private final ExamplePayloadService payloadService;
    public ExampleContentService(BaseService services, ExampleContentRepository repository, ExamplePayloadService payloadService) {
        super(repository, services);
        this.repository = repository;
        this.payloadService = payloadService;
    }

    @Override
    public ExampleContent add(Text text, String payload) {
        ExampleContent content = fetchByText(text)
                .orElseGet(()-> repository.save(ExampleContent.builder()
                        .ordinal(text.getOrdinal())
                        .text(text)
                        .build()));

        payloadService.add(content,payload);
        return content;
    }

    @Override
    public ExampleContent update(Integer ordinal, String text, Integer script, Integer language, Integer dialect) {
        return null;
    }

}
