package com.saint.kris.service;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.WordRepository;
import com.saint.kris.repository.dao.WordDaoRepository;
import com.saint.kris.web.request.WordRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class WordService {
    private final WordRepository wordRepository;
    private final WordDaoRepository wordDaoRepository;
    private final TextService textService;
    private final ContentService contentService;
    private final SoundService soundService;
    private final ScriptService scriptService;
    private final LanguageService languageService;
    private final DialectService dialectService;


    public List<WordDao> retrieveAll() {
        return wordDaoRepository.findAllProjectedByType("WORD");
    }

    public Optional<WordDao> retrieveBySku(UUID sku) {
        return wordDaoRepository.findProjectedBySku(sku);
    }


    public Optional<WordDao> retrieveByOrdinal(Integer ordinal) {
        var result = wordDaoRepository.findProjectedByOrdinal(ordinal);
        return result;
    }


    public Word add(Integer rowNum, Integer ordinal, Integer scriptOrdinal, Integer languageOrdinal, Integer dialectOrdinal,
                    Integer type, Integer root, Integer rank, String payload) {
        log.info("Adding word with rowNum={}, ordinal={}, script={}, language={}, dialect={}, type={}, root={}, rank={}, text={}",
                rowNum, ordinal, scriptOrdinal, languageOrdinal, dialectOrdinal, type, root, rank, payload);

        Script script = scriptService.findEntityByOrdinal(scriptOrdinal).orElseThrow();
        Language language = languageService.findEntityByOrdinal(languageOrdinal).orElseThrow();
        Dialect dialect = dialectService.findEntityByOrdinal(dialectOrdinal).orElseThrow();

        Word word = wordRepository.findByOrdinalAndType(ordinal,"WORD").orElseGet(() -> {
            Word w = Word.builder()
                    .sku(UUID.randomUUID())
                    .ordinal(ordinal)
                    .build();

            return wordRepository.save(w);
        });
        Text text = textService.add(word,script,language,dialect,rowNum,payload,rank);
        return word;
    }

    public Optional<Word> findByOrdinal(Integer ordinal) {
        return wordRepository.findByOrdinal(ordinal);
    }

    public Optional<Word> findByOrdinalAndType(Integer ordinal, String type) {
        return wordRepository.findByOrdinalAndType(ordinal,type);
    }
}
