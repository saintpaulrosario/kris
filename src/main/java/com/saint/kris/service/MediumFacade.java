package com.saint.kris.service;

import com.saint.kris.dao.MediumDao;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Sound;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.MediumRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public abstract class MediumFacade<E,D> {


  public abstract Optional<D> fetch(UUID sku);
    public abstract Optional<D> fetch(Integer ordinal);

   public abstract Optional<E> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect);

    public abstract Optional<E> fetchEntity(Integer ordinal);
    public abstract Optional<E> fetchEntity(UUID ordinal);


    public abstract boolean existsByCheckSum(String checkSum);

    public abstract E add(Integer row, Integer ordinal, byte[] content);

    public abstract Collection<D> fetch(Collection<UUID> identifiers);

    public abstract Collection<MediumDao> fetch();
}
