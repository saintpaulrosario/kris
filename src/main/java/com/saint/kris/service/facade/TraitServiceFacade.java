package com.saint.kris.service.facade;

import com.saint.kris.dao.TraitDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.facade.TraitRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Getter
public abstract class TraitServiceFacade<E extends Trait,D extends TraitDao> {
    private final TraitRepositoryFacade<E, D> repository;
    private final BaseService services;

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

    public Optional<E> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }


    public Optional<E> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    public E addType(Integer ordinal, Integer script, String value, Integer type) {
        Word word = services.getWordService().fetchEntity(ordinal).orElseThrow();
        Script scriptEntity = services.getScriptService().fetchEntity(script).orElseThrow();
        Text text = services.getTextService().fetchByWordAndScript(word,scriptEntity).orElseThrow();
        Content content = services.getContentService().fetchByText(text).orElseThrow();
        Payload payload = services.getPayloadService().fetchByContentAndValue(content,value).orElseThrow();
        Trait trait = fetchEntityByPayload(payload).orElseThrow();
        Type typeEntity = services.getTypeService().fetchEntity(type).orElseThrow();

        return repository.save(trait);
    }

    @Transactional
    public abstract E addType(Payload payload, Type type);
}
