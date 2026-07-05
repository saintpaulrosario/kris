package com.saint.kris.repository;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Script;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ScriptRepository extends JpaRepository<Script, UUID> {
    Optional<Script> findByOrdinal(Integer ordinal);

    Optional<ScriptDao> findAllProjectedByOrdinal(Integer ordinal);

    Optional<ScriptDao> findBySku(UUID identifierUuid);

    List<ScriptDao> findAllProjectedBy();


    //Optional<Script> findByOrdinalAndLanguage_ordinal(int scriptOrdinal, int languageOrdinal);
    //@Lock(LockModeType.PESSIMISTIC_READ)
}
