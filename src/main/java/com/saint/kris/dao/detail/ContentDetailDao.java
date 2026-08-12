package com.saint.kris.dao.detail;

import com.saint.kris.dao.IdentifierDao;

import java.util.Collection;

public interface ContentDetailDao extends IdentifierDao {
    Collection<IdentifierDao> getLanguages();
    Collection<PayloadDetailDao> getPayloads();
}
