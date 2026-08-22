package com.saint.kris.repository;

import com.saint.kris.dao.LanguageTextDao;
import com.saint.kris.entity.LanguageText;
import com.saint.kris.repository.facade.TextRepository;

public interface LanguageTextRepository extends TextRepository<LanguageText, LanguageTextDao> {
}
