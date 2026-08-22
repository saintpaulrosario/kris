package com.saint.kris.service.facade;

import com.saint.kris.dao.MediumDao;
import com.saint.kris.entity.Medium;
import com.saint.kris.repository.facade.MediumRepositoryFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public abstract class MediumServiceFacade<E extends Medium,D extends MediumDao> {
    private final MediumRepositoryFacade<E,D> repository;

    public abstract E add(Integer row, Integer ordinal, byte[] content);

  public Optional<D> fetch(UUID sku){
      return repository.findProjectedBySku(sku);
  }
    public Optional<D> fetch(Integer ordinal){
      return repository.findProjectedByOrdinal(ordinal);
    }

   public Optional<E> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect){
      return null;
   }

    public  Optional<E> fetchEntity(Integer ordinal){
      return repository.findByOrdinal(ordinal);
    }
    public  Optional<E> fetchEntity(UUID sku){
      return repository.findBySku(sku);
    }


    public  boolean existsByCheckSum(String checkSum){
      return repository.existsByCheckSum(checkSum);
    }


    public  Collection<D> fetch(Collection<UUID> skus){
        return repository.findAllProjectedBySkuIn(skus);
    }

    public Collection<D> fetch(){
        return repository.findAllProjectedBy();
    }
}
