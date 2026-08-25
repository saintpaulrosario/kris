package com.saint.kris.service.facade;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.facade.TextRepositoryFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@RequiredArgsConstructor
@Service
public abstract class TextServiceFacade<E extends Text ,D extends TextDao> {
    private final TextRepositoryFacade<E,D> repository;
    @Transactional
    public abstract E add(Word word, Integer script, String payload);

    public  Optional<D> fetch(Integer ordinal){
        return repository.findProjectedByOrdinal(ordinal);
    }

    public  Optional<E> fetchEntity(Integer ordinal){
        return repository.findByOrdinal(ordinal);
    }

    public  Optional<E> fetchEntity(UUID sku){
        return repository.findBySku(sku);
    }

    public  Optional<E> fetchByWordAndScript(Word word, Script script){
        return  repository.findByWordAndScript(word,script);
    }
    public Collection<D> fetchAll(){
        return repository.findAllProjectedBy();
    }

    public  Collection<IdentifierDao> findAllProjectedBy(Example<E> example){
        return repository.getAllProjectedBy(example);
    }

    public  Collection<D> fetchAllByWordAndScripts(UUID sku, List<UUID> scripts){
        return repository.findAllProjectedByWord_skuAndScript_SkuIn(sku,scripts);
    }

    public Optional<D> fetch(UUID sku){
        return repository.findProjectedBySku(sku);
    }

    public Collection<D> fetch(Collection<UUID> skus){
        return repository.findAllProjectedBySkuIn(skus);
    }

    public Collection<D> fetch(Collection<UUID> skus, Set<UUID> scripts){
        return  repository.findAllProjectedBySkuInAndScript_skuIn(skus,scripts);
    }

    public Collection<D> fetchByScriptSkus(Collection<UUID> scripts){
        return  repository.findAllProjectedByScript_skuIn(scripts);
    }
}
