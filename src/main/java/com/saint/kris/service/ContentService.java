package com.saint.kris.service;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ContentRepository;
import lombok.Getter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@Getter
public class ContentService extends ContentFacade<Content,ContentDao, Text> {
    private final ContentRepository contentRepository;

    public ContentService(BaseService services,ContentRepository contentRepository) {
        super(services);
        this.contentRepository = contentRepository;
    }

    @Override
    public Optional<Content> fetchEntity(UUID sku) {
        return contentRepository.findBySkuAndType(sku,"WORD");
    }

    @Override
    public Optional<Content> fetchEntity(Integer ordinal) {
        return contentRepository.findByOrdinalAndType(ordinal,"WORD");
    }

    @Override
    public Optional<ContentDao> fetch(UUID sku) {
        return contentRepository.findProjectedBySkuAndType(sku,"WORD");
    }

    @Override
    public Optional<ContentDao> fetch(Integer ordinal) {
        return contentRepository.findProjectedByOrdinalAndType(ordinal,"WORD");
    }

    @Override
    public Collection<ContentDao> fetchAll() {
       // return contentRepository.findAllProjectedByType("WORD");
        return null;
    }

    @Override
    public Page<ContentDao> fetchAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        return contentRepository.findAllProjectedByType(pageable,"WORD");
    }


    @Override
    public Optional<Content> fetchByOrdinalScriptAndLanguage(Integer ordinal, Integer script, Integer language) {
        return contentRepository.findByOrdinalScriptLanguageAndType(ordinal,script,language,"WORD");
    }

    @Override
    public Content add(Word word, Word script, Text text, String payload) {
        Content content =  fetchEntity(text.getOrdinal())
                .orElseGet(() -> contentRepository.save(Content.builder()
                        .ordinal(text.getOrdinal())
                        .word(word)
                        .text(text)
                        .script(script)
                        .build()));

        getServices().getPayloadService().add(word,script ,text,content, payload);
        return content;
    }

    @Override
    public Content add(Integer ordinal, Integer rank, Integer script, Integer language, Integer dialect,String text) {
        Word word = getServices().getWordService().fetchEntity(ordinal).orElseThrow();
        Word languageEntity = getServices().getWordService().fetchEntity(language).orElseThrow();
        Word scriptEntity = getServices().getWordService().fetchEntity(script).orElseThrow();
        Text textEntity = getServices().getTextService().fetchByOrdinalTextAndScript(ordinal,text,script).orElseThrow();

        Content content =  fetchByOrdinalTextAndLanguage(ordinal,textEntity,languageEntity)
                .orElseGet(() -> contentRepository.save(Content.builder()
                        .ordinal(ordinal)
                        .word(word)
                        .text(textEntity)
                        .language(languageEntity)
                        .script(scriptEntity)
                        .build()));

        getServices().getPayloadService().add(word,scriptEntity ,textEntity,content, text);
        return content;
    }

    @Override
    public Optional<Content> fetchByOrdinalTextAndLanguage(Integer ordinal, Text text, Word language) {
        return contentRepository.fetchByOrdinalTextAndLanguage(ordinal,text,language);
    }

}
