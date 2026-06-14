package com.saint.kris.service;

import com.saint.kris.entity.Content;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.WordRepository;
import com.saint.kris.repository.view.WordViewRepository;
import com.saint.kris.web.request.TextRequest;
import com.saint.kris.web.request.WordRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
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

    public Word update(Word word) {
        return wordRepository.save(word);
    }
}
