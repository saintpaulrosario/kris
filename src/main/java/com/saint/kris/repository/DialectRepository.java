package com.saint.kris.repository;

import com.saint.kris.dao.DialectDao;
import com.saint.kris.entity.Dialect;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DialectRepository extends JpaRepository<Dialect, UUID> {
    Dialect findByOrdinal(Integer ordinal);
    DialectDao findProjectedByOrdinal(Integer ordinal);
    List<DialectDao> findAllProjectedBy();
}
