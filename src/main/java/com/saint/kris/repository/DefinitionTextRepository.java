package com.saint.kris.repository;

import com.saint.kris.dao.DefinitionTextDao;
import com.saint.kris.entity.Definition;
import com.saint.kris.entity.DefinitionText;
import com.saint.kris.repository.facade.TextRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DefinitionTextRepository extends TextRepositoryFacade<DefinitionText, DefinitionTextDao>, JpaRepository<DefinitionText, UUID> {
}
