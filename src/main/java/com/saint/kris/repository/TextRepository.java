package com.saint.kris.repository;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Text;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface TextRepository extends JpaRepository<Text, UUID> {
    Optional<Text> findByOrdinalAndType(Integer ordinal, String type);


    @Query("""
        select t from Text t where t.ordinal = ?1 and t.script.ordinal = ?2""")
    Optional<Text> findByOrdinalAndScriptAndType(Integer ordinal, Integer script, String type);

    Optional<TextDao> findProjectedByOrdinalAndType(Integer ordinal, String type);

    Collection<TextDao> findAllProjectedByType(String type);

    Optional<TextDao> findProjectedBySkuAndType(UUID sku, String type);

    Optional<Text> findBySkuAndType(UUID sku,String type);

    Page<TextDao> findAllProjectedByType(Pageable pageable, String type);

    @Query("select t from Text t where t.ordinal = ?1 and t.text = ?2 and t.type = ?3")
    Optional<Text> findByOrdinalTextAndType(Integer ordinal, String text, String type);
    //Text findbyOrdinalAndTextAndType(Integer ordinal, String text, String word);
}
