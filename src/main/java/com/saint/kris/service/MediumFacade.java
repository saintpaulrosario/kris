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
    private final MediumRepository repository;

  public abstract Optional<P> fetch(UUID sku);
    public abstract Optional<P> fetch(Integer ordinal);
    public abstract Optional<O> fetchEntity(Integer ordinal);
   public abstract Optional<O> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect);

    public boolean existByCheckSum(String checkSum){
        return repository.existsByCheckSum(checkSum);
    }

    public abstract O add(Integer ordinal,byte[] payload);
}
