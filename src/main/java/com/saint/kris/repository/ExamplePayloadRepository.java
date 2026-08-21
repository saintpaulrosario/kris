package com.saint.kris.repository;

import com.saint.kris.dao.ExamplePayloadDao;
import com.saint.kris.entity.ExamplePayload;
import com.saint.kris.repository.facade.PayloadRepository;

public interface ExamplePayloadRepository extends PayloadRepository<ExamplePayload, ExamplePayloadDao> {
}
