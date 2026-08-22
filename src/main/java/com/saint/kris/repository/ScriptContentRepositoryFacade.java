package com.saint.kris.repository;

import com.saint.kris.dao.ScriptContentDao;
import com.saint.kris.entity.ScriptContent;
import com.saint.kris.repository.facade.ContentRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ScriptContentRepositoryFacade extends ContentRepositoryFacade<ScriptContent, ScriptContentDao>, JpaRepository<ScriptContent, UUID> {
}
