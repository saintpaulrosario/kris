package com.saint.kris.repository;

import com.saint.kris.dao.TranslationTraitDao;
import com.saint.kris.entity.TranslationTrait;
import com.saint.kris.repository.facade.TraitRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface TranslationTraitRepositoryFacade extends TraitRepositoryFacade<TranslationTrait, TranslationTraitDao>, JpaRepository<TranslationTrait, UUID> {
    Collection<TranslationTraitDao> findAllProjectedByDialectIn(List<UUID> dialects);

    Collection<TranslationTraitDao> findAllProjectedBySkuInAndDialectIn(List<UUID> identifiers, List<UUID> dialects);
}
