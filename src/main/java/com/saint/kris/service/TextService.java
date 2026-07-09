package com.saint.kris.service;

import com.saint.kris.dao.TextDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.TextRepository;
import com.saint.kris.repository.dao.TextDaoRepository;
import com.saint.kris.web.request.TextRequest;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.formula.functions.T;
import org.hibernate.NonUniqueResultException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.*;

@Service
@RequiredArgsConstructor
public class TextService {
   private final TextRepository textRepository;
    private final ContentService contentService;
    private final BaseService services;

    /***
     * save a script
     * @param script persisted {@link Script}
     * @param row of the text
     * @param payload persisted object
     * @param rank of the text
     * @return a new instance or updated of @{@link Text}
     */
    @Transactional
    public Text add(Word word, Script script, Language language, Dialect dialect, List<Integer> elements, Integer row,
                    String payload, Integer rank, Collection<MediaRequest> sounds, Example example) {
        Text text =  textRepository
                .findByWord(word)
                .orElse(Text.builder()
                        .sku(UUID.randomUUID())
                        .ordinal(word.getOrdinal())
                        .build());

        text.setWord(word);
        text.setScript(script);

        text = textRepository.save(text);
        contentService.add(word,script,language,dialect,elements,text,row,payload,rank,sounds,example);

        return text;
    }

    public Optional<TextDao> findByOrdinal(Integer ordinal){
        return textRepository.findProjectedByOrdinal(ordinal);
    }


    public Collection<TextDao> retrieveAll() {
        var results = textRepository.findAllProjectedBy();
        return results;
    }

    public Optional<TextDao> retrieveBySku(UUID sku) {
        return textRepository.findProjectedBySku(sku);
    }
}
