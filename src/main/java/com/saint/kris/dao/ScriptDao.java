package com.saint.kris.dao;

import java.util.List;

public interface ScriptDao extends BaseIdentifierDao {

    //@Value("#{target.texts}")
    List<ContentDao> getContents();
}
