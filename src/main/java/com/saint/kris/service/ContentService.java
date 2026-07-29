package com.saint.kris.service;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.facade.ContentRepositoryFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@RequiredArgsConstructor
public class ContentService extends ContentFacade<Word,Content,ContentDao> {
    private final ContentRepositoryFacade<Content,ContentDao> repository;
    private final PayloadFacade<Word, WordPayload, PayloadDao> payloadService;


    @Transactional
    @Override
    public Content add(Word word,Script script, Text text, String payload) {
       Content content = fetchByOrdinalScript(word.getOrdinal(),script.getOrdinal())
               .orElseGet(()-> repository.save(Content.builder()
                               .ordinal(word.getOrdinal())
                               .word(word)
                               .script(script)
                               .text(text)
                       .build()));
        payloadService.add(word,script,text,content,payload);
       return content;
    }


    @Override
    public Optional<Content> fetchEntity(UUID sku) {
        return repository.findBySkuAndType(sku,"WORD");
    }

    @Override
    public Optional<Content> fetchEntity(Integer ordinal) {
        return repository.findByOrdinalAndType(ordinal,"WORD");
    }

    @Override
    public Optional<ContentDao> fetch(UUID sku) {
        return repository.findProjectedBySkuAndType(sku,"WORD");
    }

    @Override
    public Optional<ContentDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinalAndType(ordinal,"WORD");
    }

    @Override
    public Page<ContentDao> fetchAll(Integer page, Integer size) {
        return null;
    }

    @Override
    public Optional<Content> fetchByOrdinalScript(Integer ordinal, Integer script) {
        return repository.findByOrdinalScriptAndType(ordinal,script,"WORD");
    }


    @Override
    public Optional<Content> fetchByOrdinalScriptAndLanguage(Integer ordinal, Integer script, Integer language) {
        return repository.findByOrdinalScriptLanguageAndType(ordinal,script,language,"WORD");
    }

}
