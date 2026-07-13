package com.saint.kris.repository;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.Future;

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
