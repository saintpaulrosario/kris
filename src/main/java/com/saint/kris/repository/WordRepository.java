package com.saint.kris.repository;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Word;
import com.saint.kris.model.Types;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.scheduling.annotation.Async;

import java.util.*;
import java.util.concurrent.Future;

public interface WordRepository extends JpaRepository<Word, UUID> {
    Optional<Word> findByOrdinal(Integer ordinal);

    Optional<WordDao> findProjectedBySku(UUID sku);

    Optional<WordDao> findProjectedByOrdinal(Integer ordinal);

    Collection<WordDao> findAllProjectedBy();
    // use PagedModel
    Page<WordDao> findAllProjectedBy(
            Pageable pageable
    );

    Optional<Word> findBySku(UUID sku);

    @Query("select w from Word w inner join w.types types where w.ordinal = ?1 and types in ?2")
    Optional<Word> findByOrdinalAndTypesIn(Integer ordinal, Collection<Types> types);

}
