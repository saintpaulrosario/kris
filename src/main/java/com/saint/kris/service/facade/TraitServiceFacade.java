package com.saint.kris.service.facade;

import com.saint.kris.dao.TraitDao;
import com.saint.kris.entity.DefinitionPayload;
import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.Payload;
import com.saint.kris.entity.Trait;
import com.saint.kris.repository.facade.TraitRepositoryFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public abstract class TraitServiceFacade<E extends Trait,D extends TraitDao> {
    private final TraitRepositoryFacade<E, D> repository;

    @Transactional
    public abstract E add(Payload payload);

    @Transactional
    public abstract E update(Payload payload, Dialect dialect);

    public  Optional<E> fetchEntityByPayload(Payload payload){
        return repository.findByPayload(payload);
    }

    public Optional<D> fetch(UUID sku){
        return repository.findProjectedBySku(sku);
    }
    public  Collection<D> fetch(List<UUID> skus){
        return repository.findAllProjectedBySkuIn(skus);
    }

    public Collection<D> fetchByDialects(List<UUID> dialects){
        return null;
    }

    public  Collection<D> fetchByIdentifersAndDialects(List<UUID> identifiers, List<UUID> dialects){
        return repository.findAllProjectedBySkuInAndDialectSkuIn(identifiers,dialects);
    }

    public  Collection<D> fetch(){
        return repository.findAllProjectedBy();
    }

}
