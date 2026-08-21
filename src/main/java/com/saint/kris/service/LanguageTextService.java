package com.saint.kris.service;

import com.saint.kris.dao.LanguageTextDao;
import com.saint.kris.entity.LanguageText;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.facade.TextRepository;
import org.springframework.stereotype.Service;

@Service
public class LanguageTextService extends TextService<LanguageText, LanguageTextDao>{
    public LanguageTextService(TextRepository<LanguageText, LanguageTextDao> repository) {
        super(repository);
    }

    @Override
    public LanguageText add(Word word, Integer script, String payload) {
        return null;
    }
}
