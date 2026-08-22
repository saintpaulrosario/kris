package com.saint.kris.service;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ExampleRepositoryFacade;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.WordServiceFacade;
import org.springframework.stereotype.Service;


@Service
public class ExampleService extends WordServiceFacade<Example,ExampleDao> {
    private final ExampleRepositoryFacade repository;
    private final BaseService services;

    public ExampleService(WordRepositoryFacade<Example, ExampleDao> repository, ExampleRepositoryFacade repository1, BaseService services) {
        super(repository);
        this.repository = repository1;
        this.services = services;
    }



    @Override
    public Example add(Integer ordinal, Integer script, String payload) {
        Example example = fetchEntity(ordinal).orElseGet(()-> repository.save(Example.builder()
                        .ordinal(ordinal)
                .build()));
        services.getTextServiceFacade().add(example,script,payload);
        return example;
    }
}
