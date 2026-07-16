package com.saint.kris.dao;

import java.util.Collection;

public interface ExamplePayloadDao extends PayloadDao {
    Collection<IdentifierDao> getExamples();
}
