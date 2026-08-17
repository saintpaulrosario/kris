package com.saint.kris.repository.facade;

import com.saint.kris.dao.TranslationDao;
import com.saint.kris.entity.Word;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WordRepositoryFacade<E,D> {
    Optional<D> findProjectedBySku(UUID sku);
    Optional<D> findProjectedBySku(Integer sku);
    Optional<E> findBySku(UUID sku);
    Optional<E> findByOrdinal(Integer ordinal);
    Page<D> findAllProjectedBy(Pageable pageable);
    //Page<WordDetailDao> getAllProjectedBy(Pageable pageable);


    Page<E> findAll(Specification<E> specification, Pageable pageable);

    Optional<D> findProjectedByOrdinal(Integer ordinal);

    Page<D> findAllProjectedByTexts_Script_SkuIn(
            Pageable pageable,
            List<UUID> scripts
    );

    Page<D> findAllProjectedByTexts_Contents_LanguagesIsNotEmpty(Pageable pageable);
}
