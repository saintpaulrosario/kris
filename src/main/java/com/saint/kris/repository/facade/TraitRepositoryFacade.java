package com.saint.kris.repository.facade;

import com.saint.kris.entity.Payload;
import com.saint.kris.entity.TranslationTrait;

import java.util.Optional;

public interface TraitRepositoryFacade<E,D> {
    Optional<E> findByPayload(Payload payload);
}
