package com.saint.kris.service;

import com.saint.kris.dao.DefinitionTextDao;
import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Definition;
import com.saint.kris.entity.DefinitionText;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.DefinitionTextRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class DefinitionTextService extends TextFacade<Definition,DefinitionText, DefinitionTextDao>{
    private final DefinitionTextRepository textRepository;
    private final DefinitionContentService contentService;
    private  final ScriptService scriptService;

    @Override
    public DefinitionText add(Definition definition, Integer script, String payload) {
        Script scriptEntity = scriptService.fetchEntity(script).orElseThrow();
        DefinitionText text = textRepository.findByWordAndScript(definition,scriptEntity)
                .orElseGet(()-> textRepository.save(DefinitionText.builder()
                                .ordinal(definition.getOrdinal())
                                .word(definition)
                                .script(scriptEntity)
                        .build()));
        contentService.add(text,payload);
        return text;
    }

    @Override
    public Optional<DefinitionTextDao> fetch(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<DefinitionTextDao> fetch(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Optional<DefinitionText> fetchEntity(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<DefinitionText> fetchEntity(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Optional<DefinitionText> fetchByWordAndScript(Word word, Script script) {
        return Optional.empty();
    }

    @Override
    public Collection<DefinitionTextDao> fetchAll() {
        return List.of();
    }

    @Override
    public Collection<IdentifierDao> findAllProjectedBy(Example<DefinitionText> example) {
        return List.of();
    }

    @Override
    public Collection<DefinitionTextDao> fetchAllByWordAndScripts(UUID sku, List<UUID> scripts) {
        return List.of();
    }

    @Override
    public Collection<DefinitionTextDao> fetch(Collection<UUID> skus, Set<UUID> scripts) {
        return List.of();
    }

    @Override
    public Collection<TextDao> fetch(Collection<UUID> skus) {
        return List.of();
    }
}
