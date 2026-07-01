package com.saint.kris.repository.dao;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WordDaoRepository extends JpaRepository<Word, UUID> {
    Optional<WordDao> findProjectedBySku(UUID sku);
    List<WordDao> findAllProjectedByType(String type);

    Optional<WordDao> findProjectedByOrdinal(Integer ordinal);

    Optional<WordDao> findProjectedBySkuAndOrdinal(UUID sku, Integer ordinal);
}
