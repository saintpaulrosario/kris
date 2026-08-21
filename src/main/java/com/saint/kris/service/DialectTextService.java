package com.saint.kris.service;

import com.saint.kris.dao.DialectTextDao;
import com.saint.kris.entity.DialectText;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.facade.TextRepository;
import org.springframework.stereotype.Service;

@Service
public class DialectTextService extends TextService<DialectText, DialectTextDao>{

    public DialectTextService(TextRepository<DialectText, DialectTextDao> repository) {
        super(repository);
    }

    @Override
    public DialectText add(Word word, Integer script, String payload) {
        return null;
    }
}
