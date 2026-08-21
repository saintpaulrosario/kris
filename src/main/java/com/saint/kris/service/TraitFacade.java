package com.saint.kris.service;

import com.saint.kris.dao.TraitDao;
import com.saint.kris.dao.TranslationTraitDao;
import com.saint.kris.entity.Payload;
import com.saint.kris.entity.TranslationPayload;
import com.saint.kris.entity.TranslationTrait;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public  abstract class TraitFacade<E,D> {
    public abstract E add(Payload payload);
    public abstract Optional<E> fetchEntityByPayload(Payload payload);

    public abstract E update(Integer ordinal, Integer definition,Integer script,String value,Integer dialect);

    public abstract Optional<D> fetch(UUID sku);
    public abstract Collection<D> fetch(List<UUID> skus);

    public abstract Collection<D> fetchByDialects(List<UUID> dialects);

    public abstract Collection<D> fetchByIdentifersAndDialects(List<UUID> identifiers, List<UUID> dialects);

    public abstract Collection<D> fetch();
}
