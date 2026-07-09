package com.saint.kris.service;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.ExampleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ExampleService {
    private final BaseService services;
    private final ExampleRepository exampleRepository;


    public Example add(int ordinal, List<Integer> words, List<Integer> ranks, int row, int script,
                       int language, int dialect, String text, Collection<MediaRequest> sounds) {

        log.info("Adding example with ordinal={}, words={}, ranks={}, row={}, script={}, language={}, dialect={}, text={}",ordinal,words,ranks,row,script,language,dialect,text);
        Example example = exampleRepository.findByOrdinal(ordinal)
                .orElseGet(() -> exampleRepository.save(Example.builder().ordinal(ordinal)
                        .build()));



        Script scriptEntity = services.getScriptService().findEntityByOrdinal(script).orElseThrow();
       Language languageEntity =  services.getLanguageService().findByOrdinal(language).orElseThrow();
       Dialect dialectEntity = services.getDialectService().findByOrdinal(dialect).orElseThrow();

       for(int i = 0; i < words.size(); i++) {
           int wordOrdinal = words.get(i);
           int rank = ranks.isEmpty() ? -1 : ranks.get(i);
           Word word = services.getWordService().findByOrdinal(wordOrdinal).orElseThrow();
           example.getWords().add(word);

           example = exampleRepository.save(example);

          Text textEntity  = services.getTextService().add(example,scriptEntity,
                  languageEntity,dialectEntity,null,row,text,rank,sounds, example);

       }
        return example;
    }

    public Optional<ExampleDao> findByOrdinal(Integer ordinalValue) {
        return exampleRepository.findProjectedByOrdinal(ordinalValue);
    }

    public Optional<ExampleDao> findBySku(UUID identifierUuid) {
        return exampleRepository.findProjectedBySku(identifierUuid);
    }
}
