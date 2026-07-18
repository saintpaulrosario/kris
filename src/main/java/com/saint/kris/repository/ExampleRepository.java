package com.saint.kris.repository;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.entity.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface ExampleRepository extends JpaRepository<Example, UUID> {
    Optional<Example> findByOrdinal(int ordinal);

    Optional<ExampleDao> findProjectedByOrdinalAndType(Integer ordinal, String type);

    Optional<ExampleDao> findProjectedBySkuAndType(UUID identifierUuid, String type);

    Collection<ExampleDao> findAllProjectedByType(String type);

    Optional<Example> findBySkuAndType(UUID sku,String type);

    Optional<Example> findByOrdinalAndType(Integer ordinal, String example);

    Page<ExampleDao> findAllProjectedByType(Pageable pageable, String type);

    // Optional<ExampleDao> findByTypeAndWords_skuIn(UUID sku);


    @Query("""
            select e from Example e inner join e.payloads payloads
            where e.type = ?1 and payloads.word.sku = ?2""")
    Optional<ExampleDao> findByWordSku(String type, UUID word);
}
