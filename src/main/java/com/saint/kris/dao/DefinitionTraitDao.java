package com.saint.kris.dao;

import java.util.Collection;

public interface DefinitionTraitDao extends TraitDao{
    Collection<IdentifierDao> getExamples();
}
