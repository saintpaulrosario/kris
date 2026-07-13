package com.saint.kris.repository;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.entity.Example;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface ExampleRepository extends JpaRepository<Example, UUID> {
    Example findByOrdinal(int ordinal);

    ExampleDao findProjectedByOrdinal(Integer ordinalValue);

    ExampleDao findProjectedBySku(UUID identifierUuid);

    Collection<ExampleDao> findAllProjectedBy();

    Example findBySku(UUID sku);
}
