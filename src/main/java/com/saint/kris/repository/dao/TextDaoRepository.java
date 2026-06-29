package com.saint.kris.repository.dao;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Text;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TextDaoRepository extends JpaRepository<Text, UUID> {
    List<TextDao> findAllProjectedBy();

    Optional<TextDao> findProjectedBySku(UUID sku);

    Optional<TextDao> findProjectedByOrdinal(Integer ordinal);

    List<TextDao> findAllProjectedByWordSku(UUID sku);

    Optional<TextDao> findBySkuAndWord_Sku(UUID text, UUID word);

    List<TextDao> findByWord_Sku(UUID skuUuid);

    List<TextDao> findByWord_ordinal(Integer ordinal);
}
