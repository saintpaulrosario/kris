package com.saint.kris.dao;

import java.util.List;

public interface SoundDao extends InstrumentDao{
    List<BaseIdentityDao> getContents();
    List<BaseIdentityDao> getImages();
}
