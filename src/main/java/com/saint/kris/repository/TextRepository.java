package com.saint.kris.repository;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Text;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface TextRepository extends JpaRepository<Text, UUID> {
    Optional<Text> findByOrdinal(Integer ordinal);


    @Query("""
        select t from Text t where t.ordinal = ?1 and t.script.ordinal = ?2""")
    Optional<Text> findByOrdinalAndScript(Integer ordinal, Integer script);

    Optional<TextDao> findProjectedByOrdinal(Integer ordinal);

    Collection<TextDao> findAllProjectedBy();

    Optional<TextDao> findProjectedBySku(UUID sku);

    Optional<Text> findBySku(UUID sku);
}
