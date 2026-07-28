package com.saint.kris.repository;

import com.saint.kris.entity.DefinitionContent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DefinitionContentRepository extends JpaRepository<DefinitionContent, UUID> {
}
