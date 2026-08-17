package com.saint.kris.service;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.TextRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class TextService extends TextFacade<Word,Text, TextDao>{
    private final TextRepository repository;
    private final BaseService services;


    @Override
    public Text add(Word word, Integer script, Integer language, Integer dialect, String payload) {
        Script scriptEntity = services.getScriptService().fetchEntity(script).orElseThrow();

        Text text = fetchEntity(word.getOrdinal()).orElseGet(()-> repository
                .save(Text.textBuilder()
                        .ordinal(word.getOrdinal())
                        .word(word)
                        .script(scriptEntity)
                        .build()));

        services.getContentService().add(text,language,dialect,payload);

        return text;
    }

    @Override
    public Optional<TextDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Optional<TextDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Optional<Text> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Text> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Optional<Text> fetchByWordAndScript(Word word, Integer script) {
        return repository.findByWordAndScript_ordinal(word,script);
    }

    @Override
    public Collection<TextDao> fetchAll() {
        return repository.findAllProjectedBy();
    }

    @Override
    public Collection<IdentifierDao> findAllProjectedBy(Example<Text> example) {
        return repository.getAllProjectedBy(example);
    }

    @Override
    public Collection<TextDao> fetchAllByWordAndScripts(UUID sku, List<UUID> scripts) {
        return repository.findAllProjectedByWord_skuAndScript_SkuIn(sku,scripts);
    }

    @Override
    public Collection<TextDao> fetch(Collection<UUID> skus, Set<UUID> scripts) {
        return repository.findAllProjectedBySkuInAndScript_skuIn(skus,scripts);
    }

    @Override
    public Collection<TextDao> fetch(Collection<UUID> skus) {
        return repository.findAllProjectedBySkuIn(skus);
    }

    public Collection<TextDao> fetchAllByWord(UUID sku) {
        return repository.findAllProjectedByWord_sku(sku);
    }
}
