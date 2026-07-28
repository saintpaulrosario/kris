package com.saint.kris.service;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import com.saint.kris.model.WordModel;
import com.saint.kris.repository.ExampleRepository;
import jakarta.persistence.PersistenceException;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.dialect.Dialect;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

import static com.saint.kris.model.Types.EXAMPLE;

@Service
@Slf4j
public class ExampleService extends WordFacade<Example,ExampleDao> {
    private final ExampleRepository repository;

    public ExampleService(BaseService services, ExampleRepository repository) {
        super(services);
        this.repository = repository;
    }

    @Override
    public Example add(WordModel model) {
        try {
            Word wordEntity = getServices().getWordService().fetchEntity(model.getOrdinal()).orElseThrow();
            Word scriptEntity = getServices().getWordService().fetchEntity(model.getScript()).orElseThrow();
            Word languageEntity = getServices().getWordService().fetchEntity(model.getLanguage()).orElseThrow();
            Word dialectEntity = getServices().getWordService().fetchEntity(model.getDialect()).orElseThrow();

            Example example = fetchEntity(model.getOrdinal())
                    .orElseGet(()-> repository.save(Example.builder()
                            .ordinal(model.getOrdinal())
                            .build()));

            example.getWords().add(wordEntity);
            example = repository.save(example);

            ExampleText text = getServices().getExampleTextService().add(example,scriptEntity,
                    languageEntity,dialectEntity, model.getRow(), model.getText(), model.getRank(), null);

            example.getTexts().add(text);
            return example;
        } catch (PersistenceException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<ExampleDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinalAndType(ordinal,"EXAMPLE");
    }

    @Override
    public Optional<ExampleDao> fetch(UUID sku) {
        return repository.findProjectedBySkuAndType(sku,"EXAMPLE");
    }

    @Override
    public Collection<ExampleDao> fetchAll() {
        return repository.findAllProjectedByType("EXAMPLE");
    }

    @Override
    public Page<ExampleDao> fetchAllByMaya(Types maya, Integer page, Integer size) {
        return null;
    }


    @Override
    public Optional<Example> fetchEntity(Integer ordinal) {
        return repository.findByOrdinalAndType(ordinal,"EXAMPLE");
    }

    @Override
    public Optional<Example> fetchEntity(UUID sku) {
        return repository.findBySkuAndType(sku,"EXAMPLE");
    }

    @Override
    public Page<ExampleDao> fetchAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        return repository.findAllProjectedByType(pageable,"EXAMPLE");

    }

    @Override
    public Collection<ExampleDao> fetchByWord(UUID sku) {
        return repository.findByWordSku("EXAMPLE",sku);
    }


    @Override
    public Example update(Example example, int ordinal, int script, int language, int dialect, int rank, Integer root) {

        log.info("adding example ordinal: {} script: {}, language {} , dialect: {}  rank: {}",
                ordinal,ordinal,script,language,dialect);
        Word word = getServices().getWordService().fetchEntity(ordinal).orElseThrow(()-> new RuntimeException("word not found"));
        Payload payload = getServices().getPayloadService().update(example,script,language,dialect,ordinal,rank);

        example.getWords().add(word);
        example.getExamplePayloads().add(payload);
        example = repository.save(example);
        return example;
    }

    @Override
    public Example update(int ordinal, int rank, int wordOrdinal, int wordRank, int script, int language, int dialect) {
        Example example = fetchEntity(ordinal).orElseThrow(()-> new RuntimeException("example not found"));
        // find the word's payload
        Payload payload = getServices().getPayloadService()
                .findByOrdinalRankScriptLanguageAndDialect(wordOrdinal,wordRank,script,language,dialect).orElseThrow();

        example.getExamplePayloads().add(payload);
        example.getWords().add(payload.getWord());
         example = repository.save(example);
        return example;
    }

    @Override
    public Example add(Integer wordOrdinal,Integer mediumOrdinal, Integer mediumRank) {
        Example example = fetchEntity(wordOrdinal).orElseThrow();
        Optional<Image> exampleImages = example.getExampleImages().stream().filter(image -> mediumOrdinal.equals(image.getOrdinal()) && mediumRank.equals(image.getRank())).findAny();
        if(exampleImages.isEmpty()){
            Image image =  getServices().getImageService().fetchByOrdinalAndRank(mediumOrdinal,mediumRank).orElseThrow();
            example.getImages().add(image);
            return repository.save(example);
        }
        return example;
    }

    @Override
    public Example fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect) {
        return null;
    }

}
