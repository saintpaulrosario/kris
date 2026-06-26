package com.saint.kris.repository.dao;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Script;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ScriptDaoRepository extends JpaRepository<Script, UUID> {
    List<ScriptDao> findAllProjectedBy();
}
