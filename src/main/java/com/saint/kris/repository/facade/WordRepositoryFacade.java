package com.saint.kris.repository.facade;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.web.PagedModel;

import java.util.Optional;
import java.util.UUID;

public interface WordRepositoryFacade<W,D> extends JpaRepository<W,UUID> {
    Optional<D> findProjectedBySkuAndType(UUID sku,String type);
    Optional<D> findProjectedByOrdinalAndType(Integer sku,String type);
    Optional<W> findBySkuAndType(UUID sku,String T);
    Optional<W> findByOrdinalAndType(Integer ordinal, String type);
    PagedModel<D> findAllProjectedByType(Pageable pageable, String type);

    PagedModel<D> findAllProjectedByType(Example<D> example, Pageable pageable,String type);

}
