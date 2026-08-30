package com.saint.kris.service;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.WordRepository;
import com.saint.kris.service.facade.WordServiceFacade;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class WordService extends WordServiceFacade<Word, WordDao> {
    private final WordRepository repository;

    public WordService(WordRepository repository,ImageService imageService) {
        super(repository,imageService);
        this.repository = repository;
    }

    @Override
    public Optional<Word> fetchEntity(Integer ordinal) {
        throw  new RuntimeException("operation not supported");
    }

    @Override
    public Word add(Integer row, Integer ordinal, Integer script, String payload) {
        return null;
    }

    @Override
    public Word update(Integer ordinal1, Integer ordinal2) {
        return null;
    }

    @Override
    public Word addType(Integer ordinal, Integer type) {
        return null;
    }


    @Override
    public Word definition(Integer ordinal, Integer definition) {
        return null;
    }

    @Override
    public Optional<WordDao> fetchByTrait(UUID identifier) {
        return Optional.empty();
    }
}
