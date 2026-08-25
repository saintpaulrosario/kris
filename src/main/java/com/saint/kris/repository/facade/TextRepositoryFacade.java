package com.saint.kris.repository.facade;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface TextRepositoryFacade<E extends Text,D extends TextDao>  extends JpaRepository<E,UUID> {

    Optional<E> findByOrdinalAndScript(Integer ordinal, Integer script);

    Optional<D> findProjectedByOrdinal(Integer ordinal);

    Collection<D> findAllProjectedBy();

    Optional<D> findProjectedBySku(UUID sku);

    Optional<E> findBySku(UUID sku);

    Optional<E> findByOrdinal(Integer ordinal);

    Collection<IdentifierDao> getAllProjectedBy(Example<E> example);

    Collection<D> findAllProjectedByWord_skuAndScript_SkuIn(UUID sku, List<UUID> scripts);

    Collection<D> findAllProjectedByWord_sku(UUID sku);

    Optional<E> findByWordAndScript_ordinal(Word word, Integer script);

    Collection<D> findAllProjectedBySkuIn(Collection<UUID> skus);

    Collection<D> findAllProjectedBySkuInAndScript_skuIn(Collection<UUID> skus, Set<UUID> scripts);

    Optional<E> findByWordAndScript(Word word, Script script);

    Collection<D> findAllProjectedByScript_skuIn(Collection<UUID> scripts);
}
