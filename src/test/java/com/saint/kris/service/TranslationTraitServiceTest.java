package com.saint.kris.service;

import com.saint.kris.entity.*;
import com.saint.kris.repository.TranslationRepository;
import com.saint.kris.repository.TranslationTraitRepository;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.TraitServiceFacade;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TranslationTraitServiceTest extends Trait {

    @Mock
    private TranslationTraitService subject;

    @InjectMocks
    private BaseService baseService;

    @InjectMocks
    private TranslationTraitRepository repository;

    @InjectMocks
    private  DefinitionService definitionService;

    @InjectMocks
    private ScriptService scriptService;

    @InjectMocks
    private TranslationService translationService;

    @InjectMocks
    private ContentService contentService;

    @InjectMocks
    private DialectService dialectService;

    @InjectMocks
    private PayloadService payloadService;

    @BeforeEach
    void setUp() {
        when(definitionService.fetch(anyInt())).thenReturn(Optional.ofNullable(Definition.builder()
                        .ordinal(anyInt())
                .build()));
        when(scriptService.fetch(anyInt())).thenReturn(Optional.ofNullable(Script.builder()
                        .ordinal(anyInt())
                .build()));

        when(translationService.fetch(anyInt())).thenReturn(Optional.ofNullable(Translation.builder()
                        .ordinal(anyInt())
                .build()));

        when(payloadService.getRepository().findByContent(any())).thenReturn(Collections.emptyList());
        subject = new TranslationTraitService(repository,baseService);
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testAddSuccess(){
       TranslationTrait trait =  subject.add(1,2,3,4,"angel");
    }

    @AfterEach
    void tearDown() {
    }
}