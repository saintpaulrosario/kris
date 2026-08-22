package com.saint.kris.service;

import com.saint.kris.dao.ExampleTextDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ExampleTextRepository;
import com.saint.kris.repository.facade.TextRepositoryFacade;
import com.saint.kris.service.facade.TextServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class ExampleTextService extends TextServiceFacade<ExampleText, ExampleTextDao> {
    private final ExampleTextRepository repository;
    private final ExampleContentService contentService;

    public ExampleTextService(TextRepositoryFacade<ExampleText, ExampleTextDao> repository, ExampleTextRepository repository1, ExampleContentService contentService) {
        super(repository);
        this.repository = repository1;
        this.contentService = contentService;
    }

    @Override
    public ExampleText add(Word word, Integer script, String payload) {
        return null;
    }
}
