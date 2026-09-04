package com.saint.kris.service.facade;

import com.saint.kris.dao.MediumDao;
import com.saint.kris.entity.Medium;
import com.saint.kris.repository.facade.MediumRepositoryFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public abstract class MediumServiceFacade<E extends Medium,D extends MediumDao> {
    private final MediumRepositoryFacade<E,D> repository;

    public abstract E add(Integer row, Integer ordinal, byte[] content);

    @Transactional(readOnly = true,isolation = Isolation.READ_COMMITTED)
  public Optional<D> fetch(UUID sku){
      return repository.findProjectedBySku(sku);
  }

    @Transactional(readOnly = true,isolation = Isolation.READ_COMMITTED)
  public Optional<D> fetch(Integer ordinal){
      return repository.findProjectedByOrdinal(ordinal);
    }

    @Transactional(readOnly = true,isolation = Isolation.READ_COMMITTED)
    public  Optional<E> fetchEntity(Integer ordinal){
      return repository.findByOrdinal(ordinal);
    }

    @Transactional(readOnly = true,isolation = Isolation.READ_COMMITTED)
    public  Optional<E> fetchEntity(UUID sku){
      return repository.findBySku(sku);
    }

    @Transactional(readOnly = true,isolation = Isolation.READ_COMMITTED)
    public  boolean existsByCheckSum(String checkSum){
      return repository.existsByCheckSum(checkSum);
    }

    @Transactional(readOnly = true,isolation = Isolation.READ_COMMITTED)
    public  Collection<D> fetch(Collection<UUID> skus){
        return repository.findAllProjectedBySkuIn(skus);
    }

    @Transactional(readOnly = true,isolation = Isolation.READ_COMMITTED)
    public Collection<D> fetch(){
        return repository.findAllProjectedBy();
    }
}
