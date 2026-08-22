package com.saint.kris.repository;

import com.saint.kris.dao.LanguageContentDao;
import com.saint.kris.entity.LanguageContent;
import com.saint.kris.repository.facade.ContentRepositoryFacade;

public interface LanguageContentRepository extends ContentRepositoryFacade<LanguageContent, LanguageContentDao> {
}
