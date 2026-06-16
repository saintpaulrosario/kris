package com.saint.kris.dao;

import org.springframework.beans.factory.annotation.Value;

public interface LanguageDao {
    @Value("#{target.language.sku}")
    String getLanguage();
}
