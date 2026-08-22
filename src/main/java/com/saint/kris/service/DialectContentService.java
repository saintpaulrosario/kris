package com.saint.kris.service;

import com.saint.kris.dao.DialectContentDao;
import com.saint.kris.entity.DialectContent;
import com.saint.kris.entity.Text;
import com.saint.kris.repository.DialectContentRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.ContentServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class DialectContentService extends ContentServiceFacade<DialectContent, DialectContentDao> {
    private final DialectPayloadService payloadService;
    private final DialectContentRepositoryFacade repository;
    public DialectContentService(BaseService services, DialectPayloadService payloadService, DialectContentRepositoryFacade repository) {
        super(repository, services);
        this.payloadService = payloadService;
        this.repository = repository;
    }

    @Override
    public DialectContent add(Text text, String payload) {
        DialectContent content = fetchByText(text)
                .orElseGet(()-> repository.save(DialectContent.builder()
                        .ordinal(text.getOrdinal())
                        .text(text)
                        .build()));
        payloadService.add(content,payload);
        return content;
    }
}
