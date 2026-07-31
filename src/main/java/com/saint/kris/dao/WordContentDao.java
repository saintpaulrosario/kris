package com.saint.kris.dao;

import java.util.Collection;

public interface WordContentDao extends ContentDao{
    IdentifierDao getText();
    Collection<IdentifierDao> getPayloads();
}
