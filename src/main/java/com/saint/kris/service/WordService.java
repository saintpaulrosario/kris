package com.saint.kris.service;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.model.Types;
import com.saint.kris.repository.WordRepository;
import com.saint.kris.repository.view.WordViewRepository;
import com.saint.kris.utility.SkuGenerator;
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
    public Word getOrSave(WordRequest request, Integer textOrdinal) {
        // check if the ordinal of text already exists for this word. if it does, return the existing word
        Optional<Word> dataBaseWord =  wordRepository.findByTexts_OrdinalIs(textOrdinal);

        return dataBaseWord.orElseGet(() -> save(request,textOrdinal));

    }

    private Word save(WordRequest request, int ordinal) {

        Word word = Word.builder()
                .sku(SkuGenerator.get(Types.WORD))
                .ordinal(ordinal)
                .build();
        return wordRepository.save(word);
    }

//    //@Transactional(Tra)
//    @Transactional
//    public Word update(Word word, List<Text> texts, List<Content> contents) {
//        word.getTexts().addAll(texts);
//        word.getContents().addAll(contents);
//        return wordRepository.save(word);
//    }

    public Optional<Word> findEntityByTextOrdinal(Integer ordinal) {
        return wordRepository.findByTexts_OrdinalIs(ordinal);
    }

    public Optional<WordDao> findByRow(Integer ordinal) {
        return null;
    }


    public List<WordDao> retrieveAll() {
        return wordViewRepository.findAllProjectedBy();
    }

    public Optional<WordDao> retrieveBySku(String sku) {
        return wordViewRepository.findBySku(sku);
    }
}
