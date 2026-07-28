package com.saint.kris.service;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import com.saint.kris.model.WordModel;
import com.saint.kris.repository.WordRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.*;

import static com.saint.kris.model.Types.*;

@Service
@Slf4j
public class WordService extends WordFacade<Word,WordDao> {
    private final WordRepository repository;

    public WordService(BaseService services, WordRepository wordRepository) {
        super(services);
        this.repository = wordRepository;
    }

    @Override
    @Transactional
    public Word add(WordModel model) {
        try {
            log.info("Adding word with ordinal={}, scriptOrdinal={}, languageOrdinal={}, dialectOrdinal={}, rowNum={}, payload={}",
                    model.getOrdinal(), model.getScript(), model.getLanguage(), model.getDialect(), model.getRow(), model.getText());

            Word scriptEntity = fetchEntity(model.getScript()).orElse(Word.builder()
                    .ordinal(model.getScript())
                    .build());

            scriptEntity.getMaya().add(SCRIPT);
            scriptEntity = repository.save(scriptEntity);

            Word languageEntity = fetchEntity(model.getLanguage()).orElse(Word.builder()
                    .ordinal(model.getLanguage())
                    .build());

            languageEntity.getMaya().add(LANGUAGE);
            languageEntity = repository.save(languageEntity);

            Word dialectEntity = fetchEntity(model.getDialect()).orElse(Word.builder()
                    .ordinal(model.getDialect())
                    .build());

            dialectEntity.getMaya().add(DIALECT);
            dialectEntity = repository.save(dialectEntity);

            Word wordEntity = fetchEntity(model.getOrdinal()).orElseGet(()-> repository.save(Word.builder()
                    .ordinal(model.getOrdinal())
                    .build()));

            getServices().getTextService()
                    .add(wordEntity,scriptEntity,languageEntity,dialectEntity, model.getRow(), model.getText(), model.getRank(), null);

            return wordEntity;

        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<WordDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinalAndType(ordinal,"WORD");
    }

    @Override
    public Optional<WordDao> fetch(UUID sku) {
        return repository.findProjectedBySkuAndType(sku,"WORD");
    }

    @Override
    public Collection<WordDao> fetchAll() {
        return repository.findAllProjectedByType("WORD");
    }

    @Override
    public Page<WordDao> fetchAllByMaya(Types maya,Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        return repository.findAllProjectedByTypeAndMaya(pageable,"WORD",Set.of(maya));
    }


    @Override
    public Optional<Word> fetchEntity(Integer ordinal) {
        return repository.findByOrdinalAndType(ordinal,"WORD");
    }

    @Override
    public Optional<Word> fetchEntity(UUID sku) {
        return repository.findBySkuAndType(sku,"WORD");
    }

    public Optional<Word> fetchEntityByType(Integer ordinal, Collection<Types> types) {
        return repository.findByOrdinalAndMaya(ordinal,types);
    }

    public Optional<Word> fetchEntityByType(Integer ordinal, Types type) {
        return repository.findByOrdinalAndMaya(ordinal,Set.of(type));
    }


    @Override
    public Page<WordDao> fetchAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        return repository.findAllProjectedByType(pageable,"WORD");

    }

    @Override
    public Collection<WordDao> fetchByWord(UUID sku) {
        return new ArrayList<>();
    }

    @Override
    public Example update(Example example, int ordinal, int script, int language, int dialect, int rank, Integer root) {
        return null;
    }

    @Override
    public Word update(int ordinal, int rank, int wordOrdinal, int wordRank, int script, int language, int dialect) {
        return null;
    }

    @Override
    public Word add(Integer ordinal, Integer imageOrdinal, Integer imageRank) {
        log.info("adding image ordinal {} rank {} for word with ordinal {}",imageOrdinal,imageRank,ordinal);
        Word word = fetchEntity(ordinal).orElseThrow();
       Optional<Image> wordImage =   word.getImages().stream()
               .filter(image -> image.getOrdinal().equals(imageOrdinal) && image.getRank().equals(imageRank)).findAny();
       if(wordImage.isEmpty()){
           Image image = getServices().getImageService().fetchByOrdinalAndRank(imageOrdinal,imageRank)
                   .orElseThrow();
           word.getImages().add(image);

           return repository.save(word);
       }
        return word;
    }

    @Override
    public Word fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect) {
        throw new RuntimeException("operation not available");
    }

}
