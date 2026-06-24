package com.saint.kris.dao;

import java.util.List;

public interface LanguageDao extends BaseIdentifierDao {
    //@Value("#{target.language.sku}")
    List<BaseIdentifierDao> getScripts();
    List<ContentDao> getContents();
}
