package com.saint.kris.service;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.dao.SoundDao;
import com.saint.kris.dao.TranslationPayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TranslationPayloadRepository;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class TranslationPayloadService extends PayloadFacade<TranslationText,TranslationContent, TranslationPayload, TranslationPayloadDao> {
    private final TranslationPayloadRepository repository;
    private final BaseService services;


    @Override
    public TranslationPayload add(Script script, TranslationText text, TranslationContent content, String value) {
        TranslationPayload payload = fetchByOrdinalScriptAndValue(content.getOrdinal(), script.getOrdinal(),value).orElse(TranslationPayload
                .builder()
                        .ordinal(content.getOrdinal())
                        .text(text)
                        .content(content)
                        .value(value)
                .build());

        payload = repository.save(payload);
        return payload;
    }
    
    @Override
    public Optional<TranslationPayload> fetchByOrdinalScriptAndValue( Integer ordinal, Integer script,String value) {
        return repository.findByOrdinalAndValueAndContent_Script_Ordinal(ordinal,value,script);
    }


    @Override
    public Collection<TranslationPayload> update(
            TranslationText text,
            TranslationContent content,
            Language language,
            Dialect dialect,
            Integer rank) {

        Collection<TranslationPayload> payloads = fetchByOrdinalAndScript(content.getOrdinal(),text.getScript().getOrdinal());
        Collection<TranslationPayload> filtered = payloads.stream().filter(p-> p.getContent().equals(content))
                .collect(Collectors.toList());

        if (ObjectUtils.isEmpty(filtered)) {
            payloads.forEach(x -> x.getDialects().add(dialect));
        }

        return repository.saveAll(payloads);
    }

    @Override
    public Collection<TranslationPayload> fetchByOrdinalAndScript(Integer ordinal,Integer script) {
        return repository.findByOrdinalAndContent_Script_ordinal(ordinal,script);
    }


    @Override
    public TranslationPayload addSound(Integer ordinal, Integer dialect, Integer sound) {
        TranslationPayload entity = fetchByOrdinalAndDialect(ordinal,dialect).orElseThrow();
        Sound soundEntity =  services.getSoundService().fetchEntity(sound).orElseThrow();
        entity.getSounds().add(soundEntity);
        return repository.save(entity);
    }

    private Optional<TranslationPayload> fetchByOrdinalAndDialect(Integer ordinal, Integer dialect) {
        return repository.findByOrdinalAndDialects_ordinal(ordinal,dialect);
    }


    @Override
    public Optional<TranslationPayload> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Collection<TranslationPayload> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<TranslationPayloadDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Collection<TranslationPayloadDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

}
