package com.saint.kris.repository.view;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ContentViewRepository extends JpaRepository<Content, UUID> {
    List<ContentDao> findAllProjectedBy();

    Optional<ContentDao> findBySku(String sku);

    List<ContentDao> findAllProjectedByOrdinalOrRow(Integer ordinal, Integer row);

    List<ContentDao> findAllProjectedByOrdinal(Integer ordinal);

    List<ContentDao> findAllProjectedByRow(Integer row);
}
