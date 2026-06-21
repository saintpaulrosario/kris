package com.saint.kris.repository.view;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WordViewRepository extends JpaRepository<Word, UUID> {
    Optional<WordDao> findProjectedBySku(String sku);
    List<WordDao> findAllProjectedBy();

    Optional<WordDao> findProjectedByOrdinal(Integer sku);

    Optional<WordDao> findProjectedBySkuAndOrdinal(String sku, Integer ordinal);
}
