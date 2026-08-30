package com.saint.kris.service;

import com.saint.kris.dao.TypeDao;
import com.saint.kris.entity.Type;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.TypeRepository;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.WordServiceFacade;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class TypeService extends WordServiceFacade<Type, TypeDao> {
    private final TypeRepository repository;
    private final TypeTextService textService;
    private final BaseService services;

    public TypeService(TypeRepository repository, TypeTextService textService, BaseService services) {
        super(repository,null);
        this.repository = repository;
        this.textService = textService;
        this.services = services;
    }

    @Override
    public Optional<Type> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Type add( Integer row, Integer ordinal, Integer script, String payload) {
        Type type = fetchEntity(ordinal).orElse(Type.builder()
                        .ordinal(ordinal)
                .build());
        type.getRows().add(row);
        type = repository.save(type);
        textService.add(type,script,payload);
        return type;
    }

    @Override
    public Word update(Integer ordinal1, Integer ordinal2) {
        return null;
    }

    @Override
    public Type addType(Integer ordinal, Integer type) {
        return null;
    }

    @Override
    public Type definition(Integer ordinal, Integer definition) {
        return null;
    }

    @Override
    public Optional<TypeDao> fetchByTrait(UUID identifier) {
        return Optional.empty();
    }


}
