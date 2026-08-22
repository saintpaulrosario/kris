package com.saint.kris.repository;

import com.saint.kris.dao.DefinitionContentDao;
import com.saint.kris.entity.DefinitionContent;
import com.saint.kris.repository.facade.ContentRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DefinitionContentRepositoryFacade extends
        ContentRepositoryFacade<DefinitionContent, DefinitionContentDao>, JpaRepository<DefinitionContent, UUID> {
}
