package com.saint.kris.repository;

import com.saint.kris.dao.ExampleTextDao;
import com.saint.kris.entity.Example;
import com.saint.kris.entity.ExampleText;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Word;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface ExampleTextRepository extends JpaRepository<ExampleText, UUID> {


    @Override
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    <S extends ExampleText> S save(S entity);

    Optional<ExampleText> findByScriptAndWord(Script script, Word word);

    Optional<ExampleTextDao> findProjectedByOrdinal(Integer ordinal);

    Optional<ExampleTextDao> findProjectedBySku(UUID sku);

    Optional<ExampleText> findByOrdinal(Integer ordinal);

    Optional<ExampleText> findBySku(UUID sku);

    Collection<ExampleTextDao> findAllProjectedBy();
}
