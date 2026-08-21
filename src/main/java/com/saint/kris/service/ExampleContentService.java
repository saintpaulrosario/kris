package com.saint.kris.service;

import com.saint.kris.dao.ExampleContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.facade.ContentRepository;
import com.saint.kris.service.base.BaseService;
import org.springframework.stereotype.Service;

@Service
public class ExampleContentService extends ContentService<ExampleContent, ExampleContentDao> {
    public ExampleContentService(ContentRepository<ExampleContent, ExampleContentDao> repository, BaseService services) {
        super(repository, services);
    }

    @Override
    public ExampleContent add(Text text, String payload) {
        return null;
    }

    @Override
    public ExampleContent update(Integer ordinal, String text, Integer script, Integer language, Integer dialect) {
        return null;
    }

}
