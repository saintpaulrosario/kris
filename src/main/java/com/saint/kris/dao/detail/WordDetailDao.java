package com.saint.kris.dao.detail;

import com.saint.kris.dao.IdentifierDao;

import java.util.Collection;

public interface WordDetailDao  extends IdentifierDao {
     Collection<ImageDetailDao> getImages();
     Collection<TextDetailDao> getTexts();
}
