package com.saint.kris.repository.base;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WordBaseRepository {
    private final WordRepositoryFacade<Word, WordDao> wordRepositoryFacade;
}
