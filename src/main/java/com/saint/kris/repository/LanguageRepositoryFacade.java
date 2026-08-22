package com.saint.kris.repository;

import com.saint.kris.dao.LanguageDao;
import com.saint.kris.entity.Language;
import com.saint.kris.repository.facade.WordRepositoryFacade;

public interface LanguageRepositoryFacade extends WordRepositoryFacade<Language, LanguageDao> {
//    @Override
//    Optional<LanguageDao> findProjectedBySku(UUID sku);
}
