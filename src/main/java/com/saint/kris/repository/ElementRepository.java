package com.saint.kris.repository;

import com.saint.kris.entity.Element;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ElementRepository extends JpaRepository<Element, UUID> {
    List<Element> findAllByOrdinalIn(List<Integer> typesOrdinals);

    Optional<Element> findByOrdinal(int ordinal);
}
