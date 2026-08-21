package com.saint.kris.service;

import com.saint.kris.dao.TypeDao;
import com.saint.kris.entity.Type;
import com.saint.kris.repository.TypeRepository;
import com.saint.kris.repository.facade.WordRepository;
import com.saint.kris.service.base.BaseService;

public class TypeService extends WordService<Type, TypeDao> {
    private final TypeRepository repository;
    private final BaseService services;

    public TypeService(WordRepository<Type, TypeDao> repository, TypeRepository repository1, BaseService services) {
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
