package com.saint.kris.repository.dao;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Text;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TextDaoRepository extends JpaRepository<Text, UUID> {
    List<TextDao> findAllProjectedBy();

    Optional<TextDao> findProjectedBySku(String sku);

    Optional<TextDao> findProjectedByOrdinal(Integer ordinal);

    List<TextDao> findAllProjectedByWordSku(String sku);

}
