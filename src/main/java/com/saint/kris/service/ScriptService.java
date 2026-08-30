package com.saint.kris.service;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.ScriptRepository;
import com.saint.kris.service.facade.WordServiceFacade;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class ScriptService extends WordServiceFacade<Script, ScriptDao> {
    private final ScriptRepository repository;
    private final ScriptTextService textService;

    public ScriptService(ScriptRepository repository,
                         ImageService imageService,
                         ScriptTextService textService) {
        super(repository,imageService);
        this.textService = textService;
        this.repository = repository;
    }


    @Override
    public Optional<Script> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Transactional
    @Override
    public Script add(Integer row, Integer ordinal, Integer script, String payload) {
        try {
            Script entity = fetchEntity(ordinal).orElse(Script.builder()
                            .ordinal(ordinal)
                    .build());

            entity.getRows().add(row);
            entity = repository.save(entity);
            textService.add(entity,script,payload);
            return entity;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Page<ScriptDao> fetchAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<ScriptDao> result = repository.findAllProjectedBy(pageable);

        return result;
    }

    @Override
    public Script addType(Integer ordinal, Integer type) {
        return null;
    }


    @Override
    public Script definition(Integer ordinal, Integer definition) {
        return null;
    }

    @Override
    public Optional<ScriptDao> fetchByTrait(UUID identifier) {
        return Optional.empty();
    }

    @Override
    public Word update(Integer ordinal1, Integer ordinal2) {
        return null;
    }
}
