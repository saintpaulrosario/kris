package com.saint.kris.dao;

import org.springframework.beans.factory.annotation.Value;

import java.util.List;

public interface LanguageDao extends BaseIdentityDao {
    //@Value("#{target.language.sku}")
    List<BaseIdentityDao> getScripts();
    List<ContentDao> getContents();
}
