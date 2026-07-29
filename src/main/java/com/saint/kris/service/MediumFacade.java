package com.saint.kris.service;

import com.saint.kris.entity.Image;
import com.saint.kris.entity.Sound;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.MediumRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public abstract class MediumFacade<O,P> {


  public abstract Optional<P> fetch(UUID sku);

   public abstract Optional<O> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect);

    public abstract Optional<O> fetchByOrdinalAndRank(Integer ordinal, Integer rank);

    public abstract boolean existByCheckSum(String checkSum);

    public abstract O add(Integer row, Integer ordinal, Integer rank, byte[] payload);
}
