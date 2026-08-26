package com.saint.kris.dao;

import java.util.Collection;

public interface ContentDao extends IdentifierDao {
    IdentifierDao getText();
    Collection<IdentifierDao> getPayloads();
    Collection<IdentifierDao> getLanguages();
    Collection<Integer> getRows();
}
