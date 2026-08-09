package com.saint.kris.dao;

import java.util.Collection;

public interface SoundDao extends MediumDao {
    Collection<IdentifierDao> getPayloads();
    Collection<IdentifierDao> getDialects();
}
