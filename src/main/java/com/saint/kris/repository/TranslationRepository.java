package com.saint.kris.repository;

import com.saint.kris.dao.TranslationDao;
import com.saint.kris.entity.Translation;
import com.saint.kris.repository.facade.WordRepositoryFacade;

public interface TranslationRepository extends WordRepositoryFacade<Translation, TranslationDao> {

}
