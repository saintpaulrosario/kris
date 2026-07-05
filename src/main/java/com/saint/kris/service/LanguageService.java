package com.saint.kris.service;

import com.saint.kris.dao.LanguageDao;
import com.saint.kris.entity.Language;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Text;
import com.saint.kris.exception.AppException;
import com.saint.kris.repository.LanguageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.ErrorResponse;

import java.util.*;

@RequiredArgsConstructor
@Service
public class LanguageService {
    private final LanguageRepository languageRepository;
    private final ScriptService scriptService;
    private final TextService textService;

    public Optional<Language> findByOrdinal(Integer ordinal) {
        return languageRepository.findByOrdinal(ordinal);
    }

    @Transactional
    public Language add(int row, int ordinal, int scriptOrdinal, String payload,int rank) {
        Script script = scriptService.findEntityByOrdinal(scriptOrdinal).orElseThrow(() -> {

                    Exception e = new RuntimeException("Script not found");
                    Map<String,Object> detailMessageArguments = new HashMap<>();
                    detailMessageArguments.put("script",Map.of("ordinal",scriptOrdinal));

                    var error = ErrorResponse.builder(e, HttpStatus.NOT_FOUND,"script.ordinal")
                            .detailMessageArguments(detailMessageArguments).build();

                    return new AppException("Please provided a non existing script's ordinal", error);
                }
        );

        Language language = languageRepository.findByOrdinal(ordinal).orElse(null);

        if(language == null) {
            language = Language.builder()
                    .sku(UUID.randomUUID())
                    .ordinal(ordinal)
                    .build();
            language = languageRepository.save(language);
        }

        textService.add(language,script,language,null,null,row,payload,rank);

        return language;

    }

    public Optional<Language> findEntityByOrdinal(int language) {
        return languageRepository.findByOrdinal(language);
    }

    public List<LanguageDao> fetchAll() {
        return languageRepository.findAllProjectedBy();
    }
}
