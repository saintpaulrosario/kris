package com.saint.kris.service;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.ScriptRepository;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PagedModel;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ScriptService extends WordFacade<Script, ScriptDao> {
    private final ScriptRepository repository;
    private final TextFacade<Word, Text, TextDao> textService;

    @Override
    public Script add(Integer ordinal, Integer script, String payload) {
        Script entity = fetchEntity(ordinal).orElseGet(()-> repository.save(Script.builder()
                        .ordinal(script)
                .build()));
        //textService.add(entity,entity,payload);
        return entity;
    }


    @Override
    public Optional<ScriptDao> fetch(Integer ordinal) {
       return null;
    }

    @Override
    public Optional<ScriptDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Optional<Script> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Script> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public PagedModel<ScriptDao> fetchAll(Integer page, Integer size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<ScriptDao> result = repository.findAllProjectedBy(pageable);

        return new PagedModel<>(result);
    }

}
