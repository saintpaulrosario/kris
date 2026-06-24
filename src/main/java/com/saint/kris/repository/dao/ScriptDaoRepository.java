package com.saint.kris.repository.dao;

import com.saint.kris.entity.Script;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ScriptDaoRepository extends JpaRepository<Script, UUID> {
}
