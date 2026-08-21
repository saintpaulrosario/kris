package com.saint.kris.repository;

import com.saint.kris.dao.DefinitionDao;
import com.saint.kris.entity.Definition;
import com.saint.kris.repository.facade.WordRepository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DefinitionRepository extends WordRepository<Definition, DefinitionDao> {
}
