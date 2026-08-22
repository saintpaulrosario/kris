package com.saint.kris.repository;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.facade.WordRepositoryFacade;

public interface WordRepository extends WordRepositoryFacade<Word, WordDao> {
}
