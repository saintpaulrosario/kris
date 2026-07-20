package com.saint.kris.repository;

import com.saint.kris.dao.ExampleContentDao;
import com.saint.kris.entity.ExampleContent;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface ExampleContentRepository extends JpaRepository<ExampleContent, UUID> {
    @Query("""
    select c from ExampleContent c where c.ordinal = ?1 and c.script.ordinal = ?2 and c.language.ordinal = ?3 and c.type = ?4""")
    Optional<ExampleContent> findByOrdinalScriptLanguageAndType(Integer ordinal, Integer script, Integer language, String type);


    @Query("""
    select c from ExampleContent c where c.ordinal = ?1 and c.script.ordinal = ?2 and c.type = ?3""")
    Optional<ExampleContent> findByOrdinalScriptAndType(Integer ordinal, Integer script, String type);

    Optional<ExampleContent> findByOrdinalAndType(Integer ordinal, String type);

    Optional<ExampleContent> findBySkuAndType(UUID sku, String word);

    Optional<ExampleContentDao> findProjectedBySkuAndType(UUID sku, String type);

    Optional<ExampleContentDao> findProjectedByOrdinalAndType(Integer ordinal, String type);

    Collection<ExampleContentDao> findAllProjectedByType(String example);
}
