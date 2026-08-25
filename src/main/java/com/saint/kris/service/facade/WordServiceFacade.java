package com.saint.kris.service.facade;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import com.saint.kris.service.ImageService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Getter
@Service
@RequiredArgsConstructor
public abstract class WordServiceFacade<E, D> {
    private final WordRepositoryFacade<E,D> repository;
    private final ImageService imageService;

    public Optional<E> fetch(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }


    public Optional<D> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    public Optional<E> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }


    public Optional<E> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    public E update(E word){
        return repository.save(word);
    }

    public Word add(Integer ordinal, Integer script, String payload) {
        return null;
    }


    public Word update(Integer ordinal1, Integer ordinal2) {
        return null;
    }


    public Word addImage(Integer ordinal, Integer image) {
        return null;
    }

    public Page<D> fetchAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<D> result = repository.findAllProjectedByTexts_Contents_LanguagesNotEmpty(pageable);

        return result;
    }


    public Page<D> fetchAllBySkus(List<UUID> skus, Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<D> result = repository.findAllProjectedByTexts_Contents_LanguagesNotEmptyAndSkuIn(skus,pageable);

        return result;
    }


    public Page<D> fetchAllByScript(Integer page, Integer size, List<UUID> scripts) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );


        Page<D> result = repository.findAllProjectedByTexts_Contents_LanguagesNotEmptyAndTextsScript_SkuIn(scripts,pageable);

        return result;
    }


    public Page<D> fetchAllBySkuAndScript(Integer page, Integer size, List<UUID> skus, List<UUID> scripts) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );


        Page<D> result = repository.findAllProjectedByTexts_Contents_LanguagesNotEmptyAndTexts_Script_SkuIn(skus, scripts,pageable);

        return result;
    }

}
