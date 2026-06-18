package com.saint.kris.service;

import com.saint.kris.dao.LanguageDao;
import com.saint.kris.entity.Language;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.LanguageRepository;
import com.saint.kris.repository.view.LanguageViewRepository;
import com.saint.kris.web.request.TextRequest;
import com.saint.kris.web.request.WordRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class LanguageService {
    private final LanguageRepository languageRepository;
    private final LanguageViewRepository languageViewRepository;

    public Language getOrSave(TextRequest request, Script script) {
        request.getTypes();
        Language language = languageRepository.findByOrdinal(request.getOrdinal())
                .orElse(Language.builder()
                        .ordinal(request.getOrdinal())
                        .sku(UUID.randomUUID().toString())
                        .build());

        language.getScripts().add(script);
        return languageRepository.save(language);

    }

    public List<LanguageDao> retrieveAll() {
        return languageViewRepository.findAllProjectedBy();
    }
}
