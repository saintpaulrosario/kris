package com.saint.kris.service;

import com.saint.kris.dao.TranslationTraitDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TranslationTraitRepository;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TranslationTraitService extends TraitServiceFacade<TranslationTrait, TranslationTraitDao> {
    private final TranslationTraitRepository repository;
    private final BaseService services;

    public TranslationTraitService(TranslationTraitRepository repository,
                                   BaseService services) {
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
    public TranslationTrait update(Payload payload, Dialect dialect) {
        TranslationTrait trait = fetchEntityByPayload(payload).orElseThrow();
        if (!dialect.equals(trait.getDialect())){
            trait.setDialect(dialect);
            trait = repository.save(trait);
        }
        return trait;
    }


    public TranslationTrait add(Integer ordinal, Integer definition,
                                Integer script, Integer dialect,String value) {
        Definition definitionEntity = services.getDefinitionService().fetchEntity(definition).orElseThrow();
        Script scriptEntity = services.getScriptService().fetchEntity(script).orElseThrow();
        Translation translation = services.getTranslationService().fetchEntity(ordinal).orElseThrow();
        TranslationText text = services.getTranslationTextService().fetchByWordAndScript(translation,scriptEntity).orElseThrow();
        Content content = services.getTranslationContentService().fetchByText(text).orElseThrow();
        Dialect dialectEntity = services.getDialectService().fetchEntity(dialect).orElseThrow();
        Collection<Payload> payloads = services.getPayloadService().fetchByContent(content);
        Payload payload = payloads.stream().filter(p-> p.getValue().equals(value)).findFirst().orElseThrow();

        TranslationTrait trait = fetchEntityByPayload(payload).orElseThrow();

        boolean definitionHasScript = definitionEntity.getTexts().stream().anyMatch(t-> t.getScript().equals(scriptEntity));
        boolean payloadHasScript = payload.getContent().getText().getScript().equals(scriptEntity);

        if (!definitionHasScript || !payloadHasScript){
            throw new RuntimeException("either definition or payload does not contain select script");
        }

        if(!trait.getDialect().equals(dialectEntity)){
            throw new RuntimeException("trait's dialect does not match definition's");
        }

        if(!payload.getDialects().contains(dialectEntity)){
            throw new RuntimeException("dialect not available for  selected payload");
        }


        translation.getDefinitions().add(definitionEntity);

        if(!trait.getDefinitions().contains(definitionEntity)){
            trait.getDefinitions().add(definitionEntity);
        }

        trait = repository.save(trait);
        return trait;
    }

    @Override
    public Collection<TranslationTraitDao> fetch(List<UUID> skus) {
        return repository.findAllProjectedBySkuIn(skus);
    }
}
