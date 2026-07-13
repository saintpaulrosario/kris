package com.saint.kris.service;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.WordRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class WordService extends WordFacade {
    private final WordRepository repository;

    public WordService(BaseService services, WordRepository wordRepository) {
        super(services);
        this.repository = wordRepository;
    }

    @Override
    public Word add(Integer rowNum, Integer ordinal, Integer scriptOrdinal, Integer languageOrdinal, Integer dialectOrdinal,
                    Integer rank, String payload) {
        try {
            log.info("Adding word with ordinal={}, scriptOrdinal={}, languageOrdinal={}, dialectOrdinal={}, rowNum={}, payload={}", ordinal, scriptOrdinal, languageOrdinal, dialectOrdinal, rowNum, payload);


            Script script = getServices().getScriptService().fetchEntity(scriptOrdinal).orElseThrow();
            Language language = getServices().getLanguageService().fetchEntity(languageOrdinal).orElseThrow();
            Dialect dialect = getServices().getDialectService().fetchEntity(dialectOrdinal).orElseThrow();


            Word word = fetchEntity(ordinal).orElse(Word.builder()
                    .ordinal(ordinal)
                    .build());

            word = repository.save(word);

            Text text = getServices().getTextService().add(word,script,language,dialect,rowNum,payload,rank);
            word.getTexts().add(text);
            return word;
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<WordDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Optional<WordDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Collection<WordDao> fetchAll() {
        return repository.findAllProjectedBy();
    }

    @Override
    public Optional<Word> fetchEntity(Integer ordinal) {
        return repository.findByOrdinalAndType(ordinal,"WORD");
    }

    @Override
    public Optional<Word> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }


    public Page<WordDao> retrieveAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        return repository.findAllProjectedByType(
                "WORD",
                pageable
        );

    }

}
