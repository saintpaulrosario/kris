package com.saint.kris.service;

import com.saint.kris.dao.TypeDao;
import com.saint.kris.entity.Type;
import com.saint.kris.repository.TypeRepositoryFacade;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.WordServiceFacade;

public class TypeService extends WordServiceFacade<Type, TypeDao> {
    private final TypeRepositoryFacade repository;
    private final BaseService services;

    public TypeService(WordRepositoryFacade<Type, TypeDao> repository, TypeRepositoryFacade repository1, BaseService services) {
        super(repository);
        this.repository = repository1;
        this.services = services;
    }

    @Override
    public Type add(Integer ordinal, Integer script, String payload) {
        Type type = fetchEntity(ordinal).orElseGet(()-> repository.save(Type.builder()
                        .ordinal(ordinal)
                .build()));
        services.getTranslationTextService().add(type,script,payload);
        return type;
    }


}
