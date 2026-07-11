package com.saint.kris.service;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.swing.text.html.Option;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class WordService {
    private final WordRepository wordRepository;
    private final BaseService services;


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

    private Optional<Word> findWordByOrdinal(Integer ordinal) {
        return wordRepository.findByOrdinalAndType(ordinal,"WORD");
    }

    @Transactional
    public Word add(Integer rowNum, Integer ordinal, Integer scriptOrdinal, Integer languageOrdinal, Integer dialectOrdinal,
                    List<Integer> elements, Integer root, Integer rank, String payload, Collection<MediaRequest> sounds, Collection<MediaRequest> images) {
        try {
            log.info("Adding word with rowNum={}, ordinal={}, script={}, language={}, dialect={}, type={}, root={}, rank={}, text={}",
                    rowNum, ordinal, scriptOrdinal, languageOrdinal, dialectOrdinal, elements, root, rank, payload);

            Script script = services.getScriptService().findEntityByOrdinal(scriptOrdinal).orElseThrow();
            Language language = services.getLanguageService().findEntityByOrdinal(languageOrdinal).orElseThrow();
            Dialect dialect = services.getDialectService().findEntityByOrdinal(dialectOrdinal).orElseThrow();


            Word word = wordRepository.findWordByOrdinal(ordinal).orElse(Word.builder()
                    .ordinal(ordinal)
                    .build());

            Collection<Image> imageList = services.getImageService().add(word,images);

            word.getImages().addAll(imageList);
            word = wordRepository.save(word);

            Text text = services.getTextService().add(word,script,language,dialect,elements,rowNum,payload,rank,sounds,null);
            word.getTexts().add(text);
            return word;
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<Word> findByOrdinal(Integer ordinal) {
        return wordRepository.findByOrdinalAndType(ordinal,"WORD");
    }

}
