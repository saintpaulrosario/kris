package com.saint.kris.dao.detail;

import com.saint.kris.dao.IdentifierDao;

import java.util.Collection;

public interface TextDetailDao extends IdentifierDao {
    IdentifierDao getScript();
    Collection<ContentDetailDao> getContents();
}
