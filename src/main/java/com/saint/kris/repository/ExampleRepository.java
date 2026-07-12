package com.saint.kris.repository;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.entity.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface ExampleRepository extends JpaRepository<Example, UUID> {
    Optional<Example> findByOrdinal(int ordinal);

    Optional<ExampleDao> findProjectedByOrdinal(Integer ordinalValue);

    Optional<ExampleDao> findProjectedBySku(UUID identifierUuid);

    Collection<ExampleDao> findAllProjectedBy();

}
