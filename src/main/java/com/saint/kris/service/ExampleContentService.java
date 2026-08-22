package com.saint.kris.service;

import com.saint.kris.dao.ExampleContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.facade.ContentRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.ContentServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class ExampleContentService extends ContentServiceFacade<ExampleContent, ExampleContentDao> {
    public ExampleContentService(ContentRepositoryFacade<ExampleContent, ExampleContentDao> repository, BaseService services) {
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
