package com.saint.kris.dao;

import java.util.Collection;

public interface AudioDao extends MediumDao {
    Collection<IdentifierDao> getPayloads();
    Collection<IdentifierDao> getDialects();
}
