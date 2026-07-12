package com.saint.kris.service;

import com.saint.kris.repository.PayloadRepository;
import org.springframework.stereotype.Service;

@Service
public class ExamplePayloadService extends  PayloadService{
    public ExamplePayloadService(PayloadRepository payloadRepository, BaseService services) {
        super(payloadRepository, services);
    }
}
