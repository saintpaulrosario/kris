package com.saint.kris.service;

import com.saint.kris.entity.Language;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.LanguageRepository;
import com.saint.kris.repository.view.LanguageViewRepository;
import com.saint.kris.web.request.WordRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class LanguageService {
    private LanguageRepository languageRepository;
    private LanguageViewRepository languageViewRepository;

    public Language save(WordRequest request ,Word word){
        Language language = languageRepository.findByOrdinal(word.getOrdinal()).orElse(
                Language.builder().ordinal(word.getOrdinal())
                        //.script(word.getScript())
                        .build());
                  languageRepository.save(language);

                  return language;
    }
}
