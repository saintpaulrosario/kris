package com.saint.kris.service;

import com.saint.kris.dao.TranslationTraitDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TranslationTraitRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TranslationTraitService extends TraitServiceFacade<TranslationTrait, TranslationTraitDao> {
    private final TranslationTraitRepositoryFacade repository;
    private final BaseService services;

    public TranslationTraitService(TranslationTraitRepositoryFacade repository, BaseService services) {
        super(repository);
        this.repository = repository;
        this.services = services;
    }

    @Override
    public TranslationTrait add(Payload payload) {
        TranslationTrait trait = fetchEntityByPayload(payload).orElseGet(()-> repository.save(TranslationTrait.builder()
                        .ordinal(payload.getOrdinal())
                        .payload(payload)
                .build()));
        return trait;
    }

    @Override
    public Optional<TranslationTrait> fetchEntityByPayload(Payload payload) {
        return repository.findByPayload(payload);
    }

    @Override
    public TranslationTrait update(Integer ordinal, Integer definition, Integer script,String value,Integer dialect) {
        Definition definitionEntity = services.getDefinitionService().fetchEntity(definition).orElseThrow();
        Script scriptEntity = services.getScriptService().fetchEntity(script).orElseThrow();
        Word word = services.getTranslationService().fetchEntity(ordinal).orElseThrow();
        TranslationText text = services.getTranslationTextService().fetchByWordAndScript(word,scriptEntity).orElseThrow();
        TranslationContent content = services.getTranslationContentService().fetchByText(text).orElseThrow();
        Dialect dialectEntity = services.getDialectService().fetchEntity(dialect).orElseThrow();
        Collection<Payload> payloads = services.getPayloadServiceFacade().fetchByContent(content);
        Payload payload = payloads.stream().filter(p-> p.getDialects().contains(dialectEntity)).findAny().orElseThrow();
        TranslationTrait trait = fetchEntityByPayload(payload).orElseThrow();
        if(!payload.getDialects().contains(dialectEntity)){
            throw new RuntimeException("dialect not available in selected payload");
        }

        if(!trait.getDefinitions().contains(definitionEntity)){
            trait.getDefinitions().add(definitionEntity);
            trait = repository.save(trait);
        }

        return trait;
    }

    @Override
    public Optional<TranslationTraitDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Collection<TranslationTraitDao> fetch(List<UUID> skus) {
        return repository.findAllProjectedBySkuIn(skus);
    }

    @Override
    public Collection<TranslationTraitDao> fetchByDialects(List<UUID> dialects) {
        return repository.findAllProjectedByDialectIn(dialects);
    }

    @Override
    public Collection<TranslationTraitDao> fetchByIdentifersAndDialects(List<UUID> identifiers, List<UUID> dialects) {
        return repository.findAllProjectedBySkuInAndDialectIn(identifiers,dialects);
    }

    @Override
    public Collection<TranslationTraitDao> fetch() {
        return repository.findAllProjectedBy();
    }
}
