package com.saint.kris.repository;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Script;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ScriptRepository extends WordRepositoryFacade<Script, ScriptDao> ,JpaRepository<Script, UUID> {
    @Override
    Optional<Script> findByOrdinal(Integer ordinal);
}
