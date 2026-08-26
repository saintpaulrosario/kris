package com.saint.kris.service;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Text;
import com.saint.kris.repository.ContentRepository;
import com.saint.kris.repository.facade.ContentRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.ContentServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class ContentService extends ContentServiceFacade<Content, ContentDao> {
    private final ContentRepository repository;

    public ContentService(BaseService services, ContentRepository repository) {
        super(repository, services);
        this.repository = repository;
    }

    @Override
    public Content add(Text text, String payload) {
        return null;
    }

    @Override
    public Content update( Integer row, Integer ordinal, String text, Integer script, Integer language, Integer dialect) {
        throw  new RuntimeException("operation not supported");
    }
}
