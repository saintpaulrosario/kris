package com.saint.kris.service;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.TextRepository;
import com.saint.kris.service.facade.TextServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class TextService extends TextServiceFacade<Text, TextDao> {
    private final TextRepository repository;

    public TextService(TextRepository repository) {
        super(repository);
        this.repository = repository;
    }


    @Override
    public Text add(Word word, Integer script, String payload) {
        return null;
    }
}
