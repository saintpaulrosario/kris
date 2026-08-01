package com.saint.kris.dao;

import org.springframework.data.web.ProjectedPayload;

import java.util.Collection;

@ProjectedPayload
public interface TranslationDao extends WordDao {
    Collection<IdentifierDao> getTexts();
    Collection<IdentifierDao> getExamples();
}
