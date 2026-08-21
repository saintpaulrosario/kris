package com.saint.kris.service;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TranslationRepository;
import com.saint.kris.repository.facade.WordRepository;
import com.saint.kris.service.base.BaseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TranslationService extends WordService<Translation, TranslationDao> {
    private final TranslationRepository repository;
    private final BaseService services;

    public TranslationService(WordRepository<Translation, TranslationDao> repository, TranslationRepository repository1, BaseService services) {
        super(repository);
        this.repository = repository1;
        this.services = services;
    }


    @Override
    public Translation add(Integer ordinal, Integer script, String payload) {
        Translation entity = fetchEntity(ordinal).orElseGet(()-> repository.save(Translation.builder()
                .ordinal(ordinal).build()));

        services.getTranslationTextService().add(entity,script,payload);
        return entity;
    }

    @Override
    public Translation update(Integer ordinal1, Integer ordinal2) {
        return null;
    }

    @Override
    public Translation addImage(Integer ordinal, Integer imageOrdinal) {
        Translation translation = fetchEntity(ordinal).orElseThrow();
        Image image = services.getImageService().fetchEntity(imageOrdinal).orElseThrow();

        if(!translation.getImages().contains(image)){
            translation.getImages().add(image);
            translation = repository.save(translation);
        }

        return translation;
    }

}
