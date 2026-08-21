package com.saint.kris.service;

import com.saint.kris.dao.DialectPayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.DialectPayload;
import com.saint.kris.repository.facade.PayloadRepository;
import com.saint.kris.service.base.BaseService;
import org.springframework.stereotype.Service;

@Service
public class DialectPayloadService extends PayloadService<DialectPayload, DialectPayloadDao>{


    public DialectPayloadService(PayloadRepository<DialectPayload, DialectPayloadDao> repository, BaseService services) {
        super(repository, services);
    }

    @Override
    public DialectPayload add(Content content, String value) {
        return null;
    }
}
