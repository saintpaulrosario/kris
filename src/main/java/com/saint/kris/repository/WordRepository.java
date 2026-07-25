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

    Optional<WordDao> findProjectedBySkuAndType(UUID sku,String type);

    Optional<WordDao> findProjectedByOrdinalAndType(Integer ordinal,String type);

    Collection<WordDao> findAllProjectedByType(String type);
    // use PagedModel
    Page<WordDao> findAllProjectedByType(
            Pageable pageable,
            String type
    );

    Optional<Word> findBySkuAndType(UUID sku,String type);

    @Query("select w from Word w inner join w.maya maya where w.ordinal = ?1 and maya in ?2")
    Optional<Word> findByOrdinalAndMaya(Integer ordinal, Collection<Types> maya);

    Optional<Word> findByOrdinalAndType(Integer ordinal, String type);

    Page<WordDao> findAllProjectedByTypeAndMaya(Pageable pageable, String word, Collection<Types> maya);
}
