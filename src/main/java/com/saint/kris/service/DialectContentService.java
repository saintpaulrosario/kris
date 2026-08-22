package com.saint.kris.service;

import com.saint.kris.dao.DialectContentDao;
import com.saint.kris.entity.DialectContent;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.TranslationContent;
import com.saint.kris.repository.DialectContentRepository;
import com.saint.kris.repository.facade.ContentRepository;
import com.saint.kris.service.base.BaseService;
import org.springframework.stereotype.Service;

@Service
public class DialectContentService extends ContentService<DialectContent, DialectContentDao> {
    private final DialectPayloadService payloadService;
    private final DialectContentRepository repository;
    public DialectContentService(BaseService services, DialectPayloadService payloadService, DialectContentRepository repository) {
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
