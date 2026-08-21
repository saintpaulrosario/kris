package com.saint.kris.repository;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Script;
import com.saint.kris.repository.facade.WordRepository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ScriptRepository extends WordRepository<Script, ScriptDao>{
}
