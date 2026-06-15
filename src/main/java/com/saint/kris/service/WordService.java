package com.saint.kris.service;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.WordRepository;
import com.saint.kris.repository.view.WordViewRepository;
import com.saint.kris.web.request.WordRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class WordService {
    private final WordRepository wordRepository;
    private final WordViewRepository wordViewRepository;

    // create a new word
    public Word save(WordRequest request) {

        Word word = Word.builder()
                .sku(UUID.randomUUID().toString())
                .ordinal(request.getOrdinal())
                .build();

        return wordRepository.save(word);
    }

    //@Transactional(Tra)
    @Transactional
    public Word update(Word word, List<Text> texts) {
        word.getTexts().addAll(texts);
        return wordRepository.save(word);
    }

    public Optional<WordDao> findByOrdinal(Integer ordinal) {
        return null;
    }

    public Optional<WordDao> findByRow(Integer ordinal) {
        return null;
    }

    public Optional<WordDao> findByRowAndOrdinal(Integer sku, Integer ordinal) {
        Optional<WordDao> result = wordViewRepository.findByRowAndOrdinal(sku, ordinal);
        return result;
    }


    public Optional<WordDao> retrieveBySkuOrOrdinal(String sku, Integer ordinal) {
        Optional<WordDao> result = wordViewRepository.findBySkuOrOrdinal(sku, ordinal);
        return result;
    }

    public List<Word> fondAll() {
        return wordRepository.findAll();
    }

    public List<WordDao> retrieveAll() {
        return wordViewRepository.findAllProjectedBy();
    }
}
