package com.saint.kris.repository;

import com.saint.kris.dao.DialectDao;
import com.saint.kris.entity.Dialect;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DialectRepository extends JpaRepository<Dialect, UUID> {
    Optional<Dialect> findByOrdinal(Integer ordinal);
    Optional<DialectDao> findProjectedByOrdinal(Integer ordinal);
    Collection<DialectDao> findAllProjectedBy();

    Optional<DialectDao> findProjectedBySku(UUID sku);
}
