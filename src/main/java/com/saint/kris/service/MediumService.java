package com.saint.kris.service;

import com.saint.kris.dao.MediumDao;
import com.saint.kris.entity.Medium;
import com.saint.kris.repository.MediumRepository;
import com.saint.kris.service.facade.MediumFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MediumService extends MediumFacade<Medium, MediumDao> {
    private  final MediumRepository repository;

    @Override
    public Optional<MediumDao> fetch(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Optional<MediumDao> fetch(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<Medium> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect) {
        return Optional.empty();
    }

    @Override
    public Optional<Medium> fetchEntity(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<Medium> fetchEntity(UUID ordinal) {
        return Optional.empty();
    }

    @Override
    public boolean existsByCheckSum(String checkSum) {
        return false;
    }

    @Override
    public Medium add(Integer row, Integer ordinal, byte[] content) {
        return null;
    }

    @Override
    public Collection<MediumDao> fetch(Collection<UUID> identifiers) {
        return repository.findAllProjectedBySkuIn(identifiers);
    }

    @Override
    public Collection<MediumDao> fetch() {
        return repository.findAllProjectedBy();
    }
}
