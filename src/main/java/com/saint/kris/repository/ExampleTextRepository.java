package com.saint.kris.repository;

import com.saint.kris.entity.Example;
import com.saint.kris.entity.ExampleText;
import com.saint.kris.entity.Script;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Optional;
import java.util.UUID;

public interface ExampleTextRepository extends JpaRepository<ExampleText, UUID> {


    @Override
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    <S extends ExampleText> S save(S entity);

    Optional<ExampleText> findByScriptAndWord(Script script, Example word);
}
