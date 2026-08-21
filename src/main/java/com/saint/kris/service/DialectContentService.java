package com.saint.kris.service;

import com.saint.kris.dao.DialectContentDao;
import com.saint.kris.entity.DialectContent;
import com.saint.kris.entity.Text;
import com.saint.kris.repository.facade.ContentRepository;
import com.saint.kris.service.base.BaseService;
import org.springframework.stereotype.Service;

@Service
public class DialectContentService extends ContentService<DialectContent, DialectContentDao> {

    public DialectContentService(ContentRepository<DialectContent, DialectContentDao> repository, BaseService services) {
        super(repository, services);
    }

    @Override
    public DialectContent add(Text text, String payload) {
        return null;
    }
}
