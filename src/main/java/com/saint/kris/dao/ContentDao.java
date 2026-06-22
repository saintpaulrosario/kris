package com.saint.kris.dao;

import com.saint.kris.model.Types;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;

public interface ContentDao extends BaseIdentityDao{
    String getPayload();
    BaseIdentityDao getWord();
    BaseIdentityDao getText();
    List<BaseIdentityDao> getTypes();
    BaseIdentityDao getScript();
    List<BaseIdentityDao> getLanguages();
    List<BaseIdentityDao> getDialects();
    List<BaseIdentityDao> getSounds();
}
