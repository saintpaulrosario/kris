package com.saint.kris.repository;

import com.saint.kris.entity.DefinitionText;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface DefinitionTextRepository extends JpaRepository<DefinitionText, UUID> {

    @Query("""
        select t from DefinitionText t where t.ordinal = ?1 and t.script.ordinal = ?2""")
    Optional<DefinitionText> fetchByOrdinalAndScript(Integer ordinal, Integer script);
}
