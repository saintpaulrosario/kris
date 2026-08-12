package com.saint.kris.dao.detail;

import com.saint.kris.dao.IdentifierDao;

import java.util.Collection;

public interface PayloadDetailDao extends IdentifierDao {
    String getValue();
    Collection<IdentifierDao> getDialects();
    Collection<IdentifierDao> getSounds();
}
