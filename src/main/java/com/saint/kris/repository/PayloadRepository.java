package com.saint.kris.repository;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.Payload;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;

public interface PayloadRepository extends PayloadRepositoryFacade<Payload, PayloadDao> {
}
