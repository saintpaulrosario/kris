package com.saint.kris.service;

import com.saint.kris.dao.LanguageContentDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.LanguageContent;
import com.saint.kris.entity.Text;
import com.saint.kris.repository.LanguageContentRepository;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.ContentServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class LanguageContentService extends ContentServiceFacade<LanguageContent, LanguageContentDao> {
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
                .orElse(LanguageContent.builder()
                        .ordinal(text.getOrdinal())
                        .text(text)
                        .build());

        content.getRows().addAll(text.getRows());
        content = repository.save(content);
        payloadService.add(content,payload);
        return content;
    }

    @Override
    public Content update(Integer ordinal, String text, Integer script, Integer language, Integer dialect) {
        return null;
    }
}
