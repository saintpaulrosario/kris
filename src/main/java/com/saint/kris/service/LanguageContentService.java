package com.saint.kris.service;

import com.saint.kris.dao.LanguageContentDao;
import com.saint.kris.entity.LanguageContent;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.TranslationContent;
import com.saint.kris.repository.LanguageContentRepository;
import com.saint.kris.repository.facade.ContentRepository;
import com.saint.kris.service.base.BaseService;
import org.springframework.stereotype.Service;

@Service
public class LanguageContentService extends ContentService<LanguageContent, LanguageContentDao>{
    private final LanguageContentRepository repository;
    private final LanguagePayloadService payloadService;

    public LanguageContentService(BaseService services, LanguageContentRepository repository, LanguagePayloadService payloadService) {
        super(repository, services);
        this.repository = repository;
        this.payloadService = payloadService;
    }

    @Override
    public LanguageContent add(Text text, String payload) {
        LanguageContent content = fetchByText(text)
                .orElseGet(()-> repository.save(LanguageContent.builder()
                        .ordinal(text.getOrdinal())
                        .text(text)
                        .build()));
        payloadService.add(content,payload);
        return content;
    }
}
