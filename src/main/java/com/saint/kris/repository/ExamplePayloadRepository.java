package com.saint.kris.repository;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface ExamplePayloadRepository extends  JpaRepository<ExamplePayload, UUID> {

    Optional<PayloadDao> findProjectedBySku(UUID identifier);

    Collection<PayloadDao> findAllProjectedBy();

    @Override
    @Lock(LockModeType.PESSIMISTIC_FORCE_INCREMENT)
    <S extends ExamplePayload> S save(S entity);

    Optional<ExamplePayload> findByRankAndDialectAndContent(Integer rank, Dialect dialect, ExampleContent content);
}
