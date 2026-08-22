package com.saint.kris.repository;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import com.saint.kris.repository.facade.ContentRepositoryFacade;

public interface ContentRepository extends ContentRepositoryFacade<Content, ContentDao> {
}
