package com.saint.kris.dao;

import org.springframework.beans.factory.annotation.Value;

import java.util.List;

public interface TextWithContentDao {
    String getSku();
    String getOrdinal();

    List<ContentDao> getContents();
}
