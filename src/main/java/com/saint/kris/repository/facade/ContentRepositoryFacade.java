package com.saint.kris.repository.facade;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.TranslationContent;
import com.saint.kris.entity.TranslationText;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.*;

public interface ContentRepositoryFacade<E extends Content,D extends ContentDao>{
    Optional<E> findBySku(UUID sku);

    Optional<E> findByOrdinal(Integer ordinal);

    Optional<D> findProjectedBySku(UUID sku);

    Optional<D> findProjectedByOrdinal(Integer ordinal);
    Optional<E> findByOrdinalAndText_ScriptOrdinal(Integer ordinal, Integer script);

    Collection<D> findAllProjectedBySkuIn(Collection<UUID> identifiers);

    Collection<D> findAllProjectedBySkuInAndLanguages_skuIn(Collection<UUID> identifiers, Collection<UUID> languages);

    Page<D> findAllProjectedBy(Pageable pageable);

    Collection<D> findAllProjectedBySkuInAndLanguages_skuInAndText_ScriptIn(Collection<UUID> identifiers, Set<UUID> languages, Set<UUID> scripts);

    Collection<D> findAllProjectedBySkuInAndText_ScriptSkuIn(Collection<UUID> identifiers, Set<UUID> scripts);

    Collection<D> findAllProjectedBy();

    Optional<E> findByText(Text text);
}
