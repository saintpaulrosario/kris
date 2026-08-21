package com.saint.kris.service;

import com.saint.kris.dao.LanguagePayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.LanguagePayload;
import com.saint.kris.repository.facade.PayloadRepository;
import com.saint.kris.service.base.BaseService;
import org.springframework.stereotype.Service;

@Service
public class LanguagePayloadService extends PayloadService<LanguagePayload, LanguagePayloadDao>{

    public LanguagePayloadService(PayloadRepository<LanguagePayload, LanguagePayloadDao> repository, BaseService services) {
        super(repository, services);
    }

    @Override
    public LanguagePayload add(Content content, String value) {
        return null;
    }
}
