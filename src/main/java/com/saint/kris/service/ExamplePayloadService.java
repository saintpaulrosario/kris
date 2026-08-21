package com.saint.kris.service;

import com.saint.kris.dao.ExamplePayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ExamplePayloadRepository;
import com.saint.kris.repository.facade.PayloadRepository;
import com.saint.kris.service.base.BaseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ExamplePayloadService extends  PayloadService<ExamplePayload, ExamplePayloadDao>{
    private final ExamplePayloadRepository repository;

    public ExamplePayloadService(PayloadRepository<ExamplePayload, ExamplePayloadDao> repository, BaseService services, ExamplePayloadRepository repository1) {
        super(repository, services);
        this.repository = repository1;
    }

    @Override
    public ExamplePayload add(Content content, String value) {
        return null;
    }
}
