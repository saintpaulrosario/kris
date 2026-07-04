package com.saint.kris.dao;

import java.util.List;

public interface SoundDao extends InstrumentDao{
    List<PayloadDao> getPayloads();
   // List<BaseIdentifierDao> getImages();
}
