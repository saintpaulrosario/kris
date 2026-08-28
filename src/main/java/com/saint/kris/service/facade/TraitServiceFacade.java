package com.saint.kris.service.facade;

import com.saint.kris.dao.TraitDao;
import com.saint.kris.entity.*;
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
    public abstract E add(Integer row, Payload payload, Language language, Dialect dialect);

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

    public abstract E addType(TranslationPayload payload, Type type, Language language, Dialect dialect);
}
