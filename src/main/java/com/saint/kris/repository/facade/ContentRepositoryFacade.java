package com.saint.kris.repository.facade;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.TranslationContent;
import com.saint.kris.entity.TranslationText;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface ContentRepositoryFacade<E extends Content,D extends ContentDao>{
    Optional<E> findBySku(UUID sku);

    Optional<E> findByOrdinal(Integer ordinal);

    Optional<D> findProjectedBySku(UUID sku);

    Optional<D> findProjectedByOrdinal(Integer ordinal);
    Optional<E> findByOrdinalAndScript(Integer ordinal,Integer script);

    Page<D> findAllProjectedBy(Pageable pageable);

    Collection<IdentifierDao> getAllProjectedBy(Example<Content> example);
}
