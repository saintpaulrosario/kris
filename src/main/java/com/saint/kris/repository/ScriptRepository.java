package com.saint.kris.repository;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Script;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ScriptRepository extends JpaRepository<Script, UUID> {
    Optional<Script> findByOrdinal(Integer ordinal);
    Optional<Script> findBySku(UUID sku);
    Optional<ScriptDao> findProjectedByOrdinal(Integer ordinal);

    Optional<ScriptDao>  findProjectedBySku(UUID sku);

    Collection<ScriptDao> findAllProjectedBy();

    //Optional<Script> findByOrdinalAndLanguage_ordinal(int scriptOrdinal, int languageOrdinal);
    //@Lock(LockModeType.PESSIMISTIC_READ)
}
