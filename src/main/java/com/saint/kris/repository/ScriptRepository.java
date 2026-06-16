package com.saint.kris.repository;

import com.saint.kris.entity.Script;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ScriptRepository extends JpaRepository<Script, Long> {
    Optional<Script> findByOrdinal(Integer ordinal);
}
