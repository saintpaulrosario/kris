package com.saint.kris.service;

import com.saint.kris.dao.DialectContentDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.DialectContent;
import com.saint.kris.entity.Text;
import com.saint.kris.repository.DialectContentRepository;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.ContentServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class DialectContentService extends ContentServiceFacade<DialectContent, DialectContentDao> {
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
                .orElse(DialectContent.builder()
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
