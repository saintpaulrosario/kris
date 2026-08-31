package com.saint.kris.service;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Language;
import com.saint.kris.entity.Payload;
import com.saint.kris.repository.PayloadRepository;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.PayloadServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class PayloadService extends PayloadServiceFacade<Payload, PayloadDao> {
    private final PayloadRepository repository;

    public PayloadService(AudioService audioService, DialectService dialectService, BaseService services,
                          PayloadRepository repository) {
        super(repository, audioService, dialectService, services);
        this.repository = repository;
    }


    @Override
    public Payload add(Content content, String value) {
        return null;
    }

    @Override
    public Payload add(Integer ordinal, Integer definition, Integer script, Integer dialect, String value) {
        return null;
    }

    @Override
    public Payload update(Integer row, Content content, String text, Language language, Integer dialect) {
        return null;
    }

    @Override
    public Payload addType(Integer ordinal, Integer script, String value, Integer type) {
        return null;
    }

}
