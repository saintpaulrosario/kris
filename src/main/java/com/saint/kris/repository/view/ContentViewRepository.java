package com.saint.kris.repository.view;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ContentViewRepository extends JpaRepository<Content, UUID> {
    List<ContentDao> findAllProjectedBy();

    Optional<ContentDao> findBySku(String sku);

    List<ContentDao> findAllProjectedByOrdinalOrRow(Integer ordinal, Integer row);

    List<ContentDao> findAllProjectedByOrdinal(Integer ordinal);

    List<ContentDao> findAllProjectedByRow(Integer row);

    List<ContentDao> findProjectedByText_sku(String textIdentifier);

//    @Query("select c from Content c where c.word.sku = ?1")
//    Optional<Content> findByWord_Sku(String sku);

//    @Transactional
//    @Modifying
//    @Query("update Content c set c.payload = ?1 where c.sku = ?2")
//    int updatePayloadBySku(String payload, String sku);
}
