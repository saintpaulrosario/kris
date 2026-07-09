package com.saint.kris.repository;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.scheduling.annotation.Async;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.Future;

public interface WordRepository extends JpaRepository<Word, UUID> {
    Optional<Word> findByOrdinal(Integer ordinal);
    Optional<Word> findFirstByOrdinal(Integer ordinal);

    List<Word> findAllByOrdinal(Integer ordinal);

    Optional<Word>  findTopByOrdinal(Integer ordinal);

    @Query("select w from Word w where w.lastModifiedBy = ?1")
    Collection<Word> findByLastModifiedBy(String lastModifiedBy);

    Optional<WordDao> findProjectedBySku(UUID sku);

    Optional<WordDao> findProjectedByOrdinal(Integer ordinal);

    List<WordDao> findAllProjectedBy();

    List<WordDao> findAllProjectedByType(String word);

    Optional<Word> findByOrdinalAndType(Integer ordinal, String word);


    //Optional<Word> getByOrdinal(Integer ordinal);
}
