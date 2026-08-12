package com.saint.kris.dao.detail;

import com.saint.kris.dao.IdentifierDao;

import java.util.Collection;

public interface WordDetailDao  extends IdentifierDao {
     Collection<IdentifierDao> getImages();
     Collection<TextDetailDao> getTexts();
}
