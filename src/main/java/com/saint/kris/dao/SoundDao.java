package com.saint.kris.dao;

import java.util.List;

public interface SoundDao extends InstrumentDao{
    List<BaseIdentifierDao> getContents();
    List<BaseIdentifierDao> getImages();
}
