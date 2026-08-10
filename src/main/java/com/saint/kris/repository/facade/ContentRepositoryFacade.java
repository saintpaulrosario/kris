package com.saint.kris.repository.facade;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ContentRepositoryFacade<E extends Content,D extends ContentDao>{
    Optional<E> findBySku(UUID sku);

    Optional<E> findByOrdinal(Integer ordinal);

    Optional<D> findProjectedBySku(UUID sku);

    Optional<D> findProjectedByOrdinal(Integer ordinal);
    Optional<E> findByOrdinalAndText_ScriptOrdinal(Integer ordinal, Integer script);

    Page<D> findAllProjectedBy(Pageable pageable);
    Collection<D> findAllProjectedByText_SkuAndLanguages_SkuIn(UUID sku, List<UUID> languages);
}
