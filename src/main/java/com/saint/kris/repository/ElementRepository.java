package com.saint.kris.repository;

import com.saint.kris.entity.Type;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ElementRepository extends JpaRepository<Type, UUID> {
    List<Type> findAllByOrdinalIn(List<Integer> typesOrdinals);

    Optional<Type> findByOrdinal(int ordinal);
}
