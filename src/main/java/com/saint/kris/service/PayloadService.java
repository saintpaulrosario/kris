package com.saint.kris.service;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Payload;
import com.saint.kris.repository.PayloadRepository;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.PayloadServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class PayloadService extends PayloadServiceFacade<Payload, PayloadDao> {
    private final PayloadRepository repository;

    public PayloadService(BaseService services, PayloadRepository repository) {
        super(repository, services);
        this.repository = repository;
    }

    @Override
    public Payload add(Content content, String value) {
        return null;
    }
}
