package com.saint.kris.service;

import com.saint.kris.entity.Image;
import com.saint.kris.model.MediaRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public interface MediumFacade<O,P> {

    @Transactional
    O add(MediaRequest request);
    Optional<P> fetch(UUID sku);
    Optional<O> fetchByOrdinalRankAndCheckSum(Integer ordinal, Integer rank,String checkSum);
    Optional<O> findByCheckSum(String checkSum);
}
