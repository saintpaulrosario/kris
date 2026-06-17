package com.saint.kris.dao;

import org.springframework.beans.factory.annotation.Value;

import java.util.List;

public interface ScriptDao extends BaseIdentityDao {

    @Value("#{target.texts}")
    List<TextWithContentDao> getTexts();
}
