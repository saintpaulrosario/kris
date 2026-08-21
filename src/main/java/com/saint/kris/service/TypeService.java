package com.saint.kris.service;

import com.saint.kris.dao.DefinitionDao;
import com.saint.kris.dao.TypeDao;
import com.saint.kris.entity.Type;
import com.saint.kris.repository.TypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TypeService extends WordFacade<Type, TypeDao> {
    private final TypeRepository repository;
    private final BaseService services;

    @Override
    public Optional<TypeDao> fetch(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<TypeDao> fetch(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Optional<Type> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Type> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Page<TypeDao> fetchAll(Integer page, Integer size, List<UUID> scripts) {
        return null;
    }

    @Override
    public Type add(Integer ordinal, Integer script, String payload) {
        Type type = fetchEntity(ordinal).orElseGet(()-> repository.save(Type.builder()
                        .ordinal(ordinal)
                .build()));
        services.getTranslationTextService().add(type,script,payload);
        return type;
    }

    @Override
    public Type update(Integer ordinal1, Integer ordinal2) {
        return null;
    }

    @Override
    public Type addImage(Integer ordinal, Integer image) {
        return null;
    }

    @Override
    public Page<TypeDao> fetchAll(Integer page, Integer size) {
        return null;
    }

    @Override
    public Collection<TypeDao> fetch(List<UUID> identifiers) {
        return List.of();
    }

    @Override
    public Page<DefinitionDao> fetchByIdentifierSkusAndScripts(List<UUID> skus, List<UUID> scripts, Integer page, Integer size) {
        return null;
    }

    @Override
    public Page<DefinitionDao> fetchAllByIdentifierSkus(List<UUID> skus) {
        return null;
    }
}
