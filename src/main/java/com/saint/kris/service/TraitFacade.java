package com.saint.kris.service;

import com.saint.kris.entity.Payload;
import com.saint.kris.entity.TranslationPayload;
import com.saint.kris.entity.TranslationTrait;

import java.util.Optional;

public  abstract class TraitFacade<E,D> {
    public abstract E add(Payload payload);
    public abstract Optional<E> fetchEntityByPayload(Payload payload);

    public abstract E update(Integer ordinal, Integer definition,Integer script,String value,Integer dialect);
}
