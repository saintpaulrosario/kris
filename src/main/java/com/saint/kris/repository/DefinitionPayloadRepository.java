package com.saint.kris.repository;

import com.saint.kris.dao.DefinitionPayloadDao;
import com.saint.kris.entity.DefinitionPayload;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DefinitionPayloadRepository extends PayloadRepositoryFacade<DefinitionPayload, DefinitionPayloadDao> , JpaRepository<DefinitionPayload, UUID> {
}
