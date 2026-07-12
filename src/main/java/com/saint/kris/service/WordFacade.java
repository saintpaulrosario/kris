package com.saint.kris.service;

import com.saint.kris.entity.Example;
import com.saint.kris.entity.Word;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@RequiredArgsConstructor
@Getter
public abstract class WordFacade {
    private final BaseService services;


    @Transactional
    abstract Word add(Integer row, Integer ordinal, Integer script, Integer language, Integer dialect,
             Integer rank, String payload);

    abstract Word fetchEntityByOrdinal(Integer ordinal);
}
