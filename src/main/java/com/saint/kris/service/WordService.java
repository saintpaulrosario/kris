package com.saint.kris.service;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.WordRepository;
import com.saint.kris.service.facade.WordServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class WordService extends WordServiceFacade<Word, WordDao> {
    private final WordRepository repository;

    public WordService(WordRepository repository,ImageService imageService) {
        super(repository,imageService);
        this.repository = repository;
    }
}
