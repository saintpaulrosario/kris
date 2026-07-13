package com.saint.kris.service;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Word;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.UUID;

@RequiredArgsConstructor
@Getter
public abstract class WordFacade<T> {
    private final BaseService services;


    @Transactional
    public abstract Word add(Integer row, Integer ordinal, Integer script, Integer language, Integer dialect,
             Integer rank, String payload);

    public abstract WordDao fetch(Integer ordinal);
    public abstract WordDao fetch(UUID sku);
    public abstract Collection<T> fetchAll();

   public abstract Word fetchEntity(Integer ordinal);
   public abstract Word fetchEntity(UUID sku);

}
