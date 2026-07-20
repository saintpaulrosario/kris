package com.saint.kris.service;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import com.saint.kris.repository.TextRepository;
import lombok.Getter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Getter
public class TextService extends TextFacade<Text,TextDao> {
   private final TextRepository repository;


    public TextService(BaseService services,TextRepository repository) {
        super(services);
        this.repository = repository;
    }


    /***
     * add a text for a word
     * @param word persisted {@link Word}
     * @param script persisted {@link Word}
     * @param language persisted {@link Word}
     * @param dialect persisted {@link Word}
     * @param row of the word's payload
     * @param payload of the word
     * @param rank of the payload
     * @param root of the payload
     * @return instance of persisted word's text {@link Text}
     */
    @Transactional
    @Override
    public Text add(Word word, Word script, Word language, Word dialect, Integer row,
                    String payload, Integer rank, Integer root) {

        Text text = fetchByOrdinalAndScript(word.getOrdinal(),script.getOrdinal()).orElseGet(()-> repository.save(Text.builder()
                .ordinal(word.getOrdinal())
                        .word(word)
                        .script(script)
                .build()));

       Content content =  getServices().getContentService().add(word,script,language,dialect,text,row,payload,rank,root);
        text.getContents().add(content);
        return text;
    }

    @Override
    public Optional<TextDao> fetch(Integer ordinal){
        return repository.findProjectedByOrdinalAndType(ordinal,"WORD");
    }

    @Override
    public Collection<TextDao> fetchAll() {
        return repository.findAllProjectedByType("WORD");
    }

    @Override
    public Optional<TextDao> fetch(UUID sku) {
        return repository.findProjectedBySkuAndType(sku,"WORD");
    }

    @Override
    public Optional<Text> fetchEntity(Integer ordinal) {
        return repository.findByOrdinalAndType(ordinal,"WORD");
    }

    @Override
    public Optional<Text> fetchEntity(UUID sku) {
        return repository.findBySkuAndType(sku,"WORD");
    }

    @Override
    public Optional<Text> fetchByOrdinalAndScript(Integer ordinal, Integer script) {
        return repository.findByOrdinalAndScriptAndType(ordinal,script,"WORD");
    }
}
