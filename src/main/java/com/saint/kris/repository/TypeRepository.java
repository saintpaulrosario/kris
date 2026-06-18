package com.saint.kris.repository;

import com.saint.kris.entity.Type;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TypeRepository extends JpaRepository<Type,Long> {
    Optional<Type> findByOrdinal(Integer ordinal);
}
