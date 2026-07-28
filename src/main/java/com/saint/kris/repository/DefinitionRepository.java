package com.saint.kris.repository;

import com.saint.kris.entity.Definition;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DefinitionRepository extends JpaRepository<Definition, UUID> {
}
