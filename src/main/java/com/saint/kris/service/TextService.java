package com.saint.kris.service;

import com.saint.kris.dao.TextDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.TextRepository;
import com.saint.kris.repository.dao.TextDaoRepository;
import com.saint.kris.web.request.TextRequest;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.formula.functions.T;
import org.hibernate.NonUniqueResultException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.*;

@Service
@Getter
public class TextService extends TextFacade<Text,TextDao> {
   private final TextRepository textRepository;


    public TextService(BaseService services,TextRepository textRepository) {
        super(services);
        this.textRepository = textRepository;
    }


    /***
     * save a script
     * @param script persisted {@link Word}
     * @param row of the text
     * @param payload persisted object
     * @param rank of the text
     * @return a new instance or updated of @{@link Text}
     */
    @Transactional
    @Override
    public Text add(Word word, Word script,  Word language, Word dialect, Integer row,
                    String payload, Integer rank, Integer root) {

        Text text;
        if(ObjectUtils.isEmpty(script)){
            text = fetchEntity(word.getOrdinal()).orElse(Text.builder()
                            .ordinal(word.getOrdinal())
                    .build());
        }else{
             text = findByOrdinalAndScript(word.getOrdinal(),script.getOrdinal())
                    .orElse(Text.builder()
                            .ordinal(word.getOrdinal())
                            .build());
        }

        // for ease of update
        text.setWord(word);
        text.setScript(script);

        text = textRepository.save(text);
        getServices().getContentService().add(word,script,language,dialect,text,row,payload,rank,root);

        return text;
    }

    @Override
    public Optional<TextDao> fetch(Integer ordinal){
        return textRepository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Collection<TextDao> fetchAll() {
        var results = textRepository.findAllProjectedBy();
        return results;
    }

    @Override
    public Optional<TextDao> fetch(UUID sku) {
        return textRepository.findProjectedBySku(sku);
    }

    @Override
    public Optional<Text> fetchEntity(Integer ordinal) {
        return textRepository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Text> fetchEntity(UUID sku) {
        return textRepository.findBySku(sku);
    }

    @Override
    public Optional<Text> findByOrdinalAndScript(Integer ordinal, Integer script) {
        return textRepository.findByOrdinalAndScript(ordinal,script);
    }
}
