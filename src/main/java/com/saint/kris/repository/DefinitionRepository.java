package com.saint.kris.repository;

import com.saint.kris.dao.DefinitionDao;
import com.saint.kris.entity.Definition;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DefinitionRepository extends WordRepositoryFacade<Definition, DefinitionDao>, JpaRepository<Definition, UUID> {
}
