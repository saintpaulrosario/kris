package com.saint.kris.service;

import com.saint.kris.dao.TextDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TextRepository;
import com.saint.kris.repository.dao.TextDaoRepository;
import com.saint.kris.web.request.TextRequest;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.formula.functions.T;
import org.hibernate.NonUniqueResultException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TextService {
   private final TextRepository textRepository;
   private final TextDaoRepository textDaoRepository;
    private final ContentService contentService;

    /***
     * save a script
     * @param script persisted {@link Script}
     * @param row of the text
     * @param payload persisted object
     * @param rank of the text
     * @return a new instance or updated of @{@link Text}
     */
    @Transactional
    public Text add(Word word,Script script, Language language, Dialect dialect, Integer row,String payload,Integer rank) {
        Text text =  textRepository
                .findByOrdinalAndScript_ordinal(word.getOrdinal(),script.getOrdinal())
                .orElseGet(() -> Text.builder()
                        .sku(UUID.randomUUID())
                        .ordinal(word.getOrdinal())
                        .script(script)
                        .build());

        if(word instanceof Script){
            text.getWords().add(script);
        }else if(word instanceof Language){
            text.getWords().add(language);
        }else if(word instanceof Dialect){
            text.getWords().add(dialect);
        }else {
            text.getWords().add(word);
        }

        text = textRepository.save(text);
        contentService.add(word,script,language,dialect,text,row,payload,rank);
        return textRepository.save(text);
    }

    public Optional<TextDao> findByOrdinal(Integer ordinal){
        return textDaoRepository.findProjectedByOrdinal(ordinal);
    }


    public List<TextDao> retrieveAll() {
        var results = textDaoRepository.findAllProjectedBy();
        return results;
    }

    public Optional<TextDao> retrieveBySku(UUID sku) {
        return textDaoRepository.findProjectedBySku(sku);
    }
}
