package com.saint.kris.service;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class WordService extends WordFacade {
    private final WordRepository wordRepository;

    public WordService(BaseService services, WordRepository wordRepository) {
        super(services);
        this.wordRepository = wordRepository;
    }

    @Override
    public Word add(Integer rowNum, Integer ordinal, Integer scriptOrdinal, Integer languageOrdinal, Integer dialectOrdinal,
                    Integer rank, String payload) {
        try {
            log.info("Adding word with ordinal={}, scriptOrdinal={}, languageOrdinal={}, dialectOrdinal={}, rowNum={}, payload={}", ordinal, scriptOrdinal, languageOrdinal, dialectOrdinal, rowNum, payload);


            Script script = getServices().getScriptService().findEntityByOrdinal(scriptOrdinal).orElseThrow();
            Language language = getServices().getLanguageService().findEntityByOrdinal(languageOrdinal).orElseThrow();
            Dialect dialect = getServices().getDialectService().findEntityByOrdinal(dialectOrdinal).orElseThrow();


            Word word = Optional.ofNullable(fetchEntityByOrdinal(ordinal)).orElse(Word.builder()
                    .ordinal(ordinal)
                    .build());

            word = wordRepository.save(word);

            Text text = getServices().getTextService().add(word,script,language,dialect,rowNum,payload,rank);
            word.getTexts().add(text);
            return word;
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    Word fetchEntityByOrdinal(Integer ordinal) {
        return  wordRepository.findByOrdinalAndType(ordinal,"WORD").orElse(null);
    }


    public Page<WordDao> retrieveAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        return wordRepository.findAllProjectedByType(
                "WORD",
                pageable
        );

    }

    public Optional<WordDao> retrieveBySku(UUID sku) {
        return wordRepository.findProjectedBySku(sku);
    }


    public Optional<WordDao> retrieveByOrdinal(Integer ordinal) {
        var result = wordRepository.findProjectedByOrdinal(ordinal);
        return result;
    }

}
