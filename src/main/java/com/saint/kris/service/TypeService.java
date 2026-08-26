package com.saint.kris.service;

import com.saint.kris.dao.TypeDao;
import com.saint.kris.entity.Type;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.TypeRepository;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.WordServiceFacade;

public class TypeService extends WordServiceFacade<Type, TypeDao> {
    private final TypeRepository repository;
    private final BaseService services;

    public TypeService(TypeRepository repository, BaseService services) {
        super(repository,null);
        this.repository = repository;
        this.services = services;
    }

    @Override
    public Type add( Integer row, Integer ordinal, Integer script, String payload) {
        Type type = fetchEntity(ordinal).orElseGet(()-> repository.save(Type.builder()
                        .ordinal(ordinal)
                .build()));
        services.getTranslationTextService().add(type,script,payload);
        return type;
    }

    @Override
    public Word update(Integer ordinal1, Integer ordinal2) {
        return null;
    }


}
