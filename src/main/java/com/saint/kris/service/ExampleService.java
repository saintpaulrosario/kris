package com.saint.kris.service;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ExampleRepository;
import com.saint.kris.repository.facade.WordRepository;
import com.saint.kris.service.base.BaseService;
import org.springframework.stereotype.Service;


@Service
public class ExampleService extends WordService<Example,ExampleDao> {
    private final ExampleRepository repository;
    private final BaseService services;

    public ExampleService(WordRepository<Example, ExampleDao> repository, ExampleRepository repository1, BaseService services) {
        super(repository);
        this.repository = repository1;
        this.services = services;
    }



    @Override
    public Example add(Integer ordinal, Integer script, String payload) {
        Example example = fetchEntity(ordinal).orElseGet(()-> repository.save(Example.builder()
                        .ordinal(ordinal)
                .build()));
        services.getTextService().add(example,script,payload);
        return example;
    }
}
