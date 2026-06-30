package com.saint.kris.repository;

import com.saint.kris.entity.Script;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ScriptRepository extends JpaRepository<Script, UUID> {
    Optional<Script> findByOrdinal(Integer ordinal);


    //Optional<Script> findByOrdinalAndLanguage_ordinal(int scriptOrdinal, int languageOrdinal);
    //@Lock(LockModeType.PESSIMISTIC_READ)
}
