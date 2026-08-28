package com.saint.kris.service;

import com.saint.kris.dao.TranslationPayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.exception.AppException;
import com.saint.kris.repository.TranslationPayloadRepository;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.PayloadServiceFacade;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TranslationPayloadService extends PayloadServiceFacade<TranslationPayload, TranslationPayloadDao> {
    private final TranslationPayloadRepository repository;
    private final TranslationTraitService traitService;

    public TranslationPayloadService(AudioService audioService, BaseService services,
                                     TranslationPayloadRepository repository,
                                     DialectService dialectService,
                                     TranslationTraitService traitService) {
        super(repository, audioService, dialectService, services);
        this.repository = repository;
        this.traitService = traitService;
    }


    @Override
    public TranslationPayload add(Content content, String value) {
        String checkSum = getChecksum(value);
        TranslationPayload payload = fetchByContentAndValue(content,value).orElse(TranslationPayload
                .builder()
                        .ordinal(content.getOrdinal())
                        .checkSum(checkSum)
                        .content(content)
                        .value(value)
                .build());

        payload.getRows().addAll(content.getRows());
        payload = repository.save(payload);

        return payload;
    }

    @Override
    public TranslationPayload update(
            Integer row,
            Content content,
            String text,
            Language language,
            Integer dialect) {

        TranslationPayload payload = fetchByContentAndValue(content,text).orElseThrow();
        payload.setLanguage(language);
        Dialect dialectEntity = getDialectService().fetchEntity(dialect).orElseThrow();
        if (!payload.getDialects().contains(dialectEntity)) {
            payload.getDialects().add(dialectEntity);
            payload.getRows().add(row);
        }
        payload = repository.save(payload);
        traitService.add(row,payload, language,dialectEntity);
        return payload;
    }

    @Override
    public TranslationPayload addType(Integer row, Integer ordinal, String value, Integer script, Integer language, Integer dialect,Integer type) {
        Translation translation = getServices().getTranslationService().fetchEntity(ordinal).orElseThrow();
        Script scriptEntity = getServices().getScriptService().fetchEntity(script).orElseThrow();
        Text text = getServices().getTextService().fetchByWordAndScript(translation,scriptEntity).orElseThrow();
        Content content = getServices().getContentService().fetchByText(text).orElseThrow();
        TranslationPayload payload = fetchByContentAndValue(content,value).orElseThrow();
        Type typeEntity = getServices().getTypeService().fetchEntity(ordinal).orElseThrow();

        if(!payload.getTypes().contains(typeEntity)){
            payload.getTypes().add(typeEntity);
            payload.getRows().add(row);
        }
        Language languageEntity = getServices().getLanguageService().fetchEntity(language).orElseThrow();
        if (languageEntity.equals(payload.getLanguage())){
            throw new RuntimeException("payload does not equate selected language");
           // throw  new AppException()
        }
        Dialect dialectEntity = getDialectService().fetchEntity(dialect).orElseThrow();

        if(!payload.getDialects().contains(dialectEntity)){
            throw new RuntimeException("payload does not contain selected dialect");
        }

        traitService.addType(payload, typeEntity,languageEntity,dialectEntity);
        return payload;
    }


//    @Override
//    public TranslationPayload addSound(Integer ordinal, Integer dialect, Integer sound) {
//        Dialect dialectEntity = getDialectService().fetchEntity(dialect).orElseThrow();
//        TranslationPayload entity = fetchByOrdinalAndDialect(ordinal,dialectEntity).orElseThrow();
//        Audio audioEntity =  getAudioService().fetchEntity(sound).orElseThrow();
//        if(!entity.getAudios().contains(audioEntity)){
//            entity.getAudios().add(audioEntity);
//            entity = repository.save(entity);
//        }
//
//        return entity;
//    }

}
