package com.saint.kris.repository;

import com.saint.kris.entity.Example;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ExampleRepository extends JpaRepository<Example, UUID> {
    Optional<Example> findByOrdinal(int ordinal);
}
