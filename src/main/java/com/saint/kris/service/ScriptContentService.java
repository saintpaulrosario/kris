package com.saint.kris.service;

import com.saint.kris.dao.ScriptContentDao;
import com.saint.kris.entity.ScriptContent;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.TranslationContent;
import com.saint.kris.repository.ScriptContentRepository;
import com.saint.kris.repository.facade.ContentRepository;
import com.saint.kris.service.base.BaseService;
import org.springframework.stereotype.Service;

@Service
public class ScriptContentService extends ContentService<ScriptContent, ScriptContentDao>{
    private final ScriptPayloadService payloadService;
    private final ScriptContentRepository repository;

    public ScriptContentService(ScriptContentRepository repository, BaseService services,
                                ScriptPayloadService payloadService) {
        super(repository, services);
        this.payloadService = payloadService;
        this.repository = repository;
    }


    @Override
    public ScriptContent add(Text text, String payload) {
        ScriptContent content = fetchByText(text)
                .orElseGet(()-> repository.save(ScriptContent.builder()
                        .ordinal(text.getOrdinal())
                        .text(text)
                        .build()));
        payloadService.add(content,payload);
        return content;
    }
}
