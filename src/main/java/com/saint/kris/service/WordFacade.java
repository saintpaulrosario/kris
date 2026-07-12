package com.saint.kris.service;

import com.saint.kris.entity.Word;
import org.springframework.transaction.annotation.Transactional;

public interface WordFacade {

    @Transactional
    Word add(Integer row, Integer ordinal, Integer script, Integer language, Integer dialect,
             Integer rank, String payload);
}
