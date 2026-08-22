package com.saint.kris.dao;

import java.util.Collection;

public interface TranslationTraitDao  extends TraitDao{
    Collection<IdentifierDao> getDefinitions();
}
