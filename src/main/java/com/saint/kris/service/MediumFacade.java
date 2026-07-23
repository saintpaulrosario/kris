package com.saint.kris.service;

import com.saint.kris.entity.Image;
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
    private final MediumRepository repository;

    @Transactional
   public abstract O add(MediaRequest request);
  public abstract Optional<P> fetch(UUID sku);
  public abstract Optional<O> findByRankOrdinalOrCheckSum(Integer ordinal, Integer rank,String checkSum);


   public abstract Optional<O> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect);

    public abstract Optional<O> fetchByOrdinalAndRank(Integer ordinal, Integer rank);

    public boolean existByCheckSum(String checkSum){
        return repository.existsByCheckSum(checkSum);
    }
}
