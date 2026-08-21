package com.saint.kris.service;

import com.saint.kris.dao.ScriptContentDao;
import com.saint.kris.entity.ScriptContent;
import com.saint.kris.entity.Text;
import com.saint.kris.repository.ScriptContentRepository;
import com.saint.kris.repository.facade.ContentRepository;
import com.saint.kris.service.base.BaseService;
import org.springframework.stereotype.Service;

@Service
public class ScriptContentService extends ContentService<ScriptContent, ScriptContentDao>{
    private ScriptContentRepository repository;

    public ScriptContentService(ContentRepository<ScriptContent, ScriptContentDao> repository, BaseService services) {
        super(repository, services);
    }


    @Override
    public ScriptContent add(Text text, String payload) {
        return null;
    }
}
