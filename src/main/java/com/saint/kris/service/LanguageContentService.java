package com.saint.kris.service;

import com.saint.kris.dao.LanguageContentDao;
import com.saint.kris.entity.LanguageContent;
import com.saint.kris.entity.Text;
import com.saint.kris.repository.LanguageContentRepository;
import com.saint.kris.repository.facade.ContentRepository;
import com.saint.kris.service.base.BaseService;
import org.springframework.stereotype.Service;

@Service
public class LanguageContentService extends ContentService<LanguageContent, LanguageContentDao>{
    private final LanguageContentRepository repository;

    public LanguageContentService(ContentRepository<LanguageContent, LanguageContentDao> repository, BaseService services, LanguageContentRepository repository1) {
        super(repository, services);
        this.repository = repository1;
    }

    @Override
    public LanguageContent add(Text text, String payload) {
        return null;
    }
}
