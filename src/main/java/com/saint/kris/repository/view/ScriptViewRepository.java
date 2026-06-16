package com.saint.kris.repository.view;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Script;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScriptViewRepository extends JpaRepository<Script, Long> {
    List<ScriptDao> findAllProjectedBy();
}
