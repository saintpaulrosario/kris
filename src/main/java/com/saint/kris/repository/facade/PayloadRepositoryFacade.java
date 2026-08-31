package com.saint.kris.repository.facade;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface PayloadRepositoryFacade<E extends Payload,D extends PayloadDao> extends JpaRepository<E,UUID> {
    Optional<E> findBySku(UUID sku);

    Collection<E> findByOrdinal(Integer ordinal);

    Optional<D> findProjectedBySku(UUID sku);

    Collection<D> findProjectedByOrdinal(Integer ordinal);

    Collection<IdentifierDao> getAllProjectedBy(Example<E> example);

    Collection<D> findAllByContent_SkuAndContent_Languages_SkuAndDialects_SkuIn(UUID content, UUID language, Collection<UUID> dialects);

    Collection<PayloadDao> findAllByContent_SkuAndContent_Languages_SkuIs(UUID content, UUID language);

    Collection<D> findAllProjectedBySkuIn(Collection<UUID> identifiers);

    Collection<D> findAllProjectedBySkuInAndDialects_skuIn(Collection<UUID> identifiers, Collection<UUID> dialects);

    Collection<D> findAllProjectedBy();

    Collection<E> findByContent(Content content);

    Optional<E> findByValueAndContent(String value, Content content);

    Optional<E> findByOrdinalAndDialectsIn(Integer ordinal, List<Dialect> list);

    boolean existsByCheckSum(String checkSum);

    Optional<E> findByCheckSumAndContent(String checkSum, Content content);


    Collection<D> findAllProjectedByAndLanguageNotNull();

}
