package com.saint.kris.service;

import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.Language;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Text;
import com.saint.kris.exception.AppException;
import com.saint.kris.repository.DialectRepository;
import com.saint.kris.repository.dao.DialectDaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.ErrorResponse;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DialectService {
    private final DialectRepository dialectRepository;
    private final DialectDaoRepository dialectDaoRepository;
    private final ScriptService scriptService;
    private final LanguageService languageService;
    private final TextService textService;

    public Optional<Dialect> findByOrdinal(Integer ordinal) {
        return dialectRepository.findByOrdinal(ordinal);
    }

    public Dialect add(int scriptOrdinal, int languageOrdinal, int rowNum, int ordinal, String payload) {

        Script script = scriptService.findByOrdinal(scriptOrdinal)
                .orElseThrow(()-> {
                    Exception e = new RuntimeException("Script not found");

            ErrorResponse errorResponse = ErrorResponse
                    .builder(e, HttpStatus.NOT_FOUND, "Script.ordinal")
                    .detailMessageArguments(Map.of("script",Map.of("ordinal",scriptOrdinal)))
                    .build();

                    return new AppException("please provided an existing script", errorResponse);
        });

        Language language = languageService.findByOrdinal(languageOrdinal)
                .orElseThrow(()-> {
                    Exception e = new RuntimeException("language not found");

                    ErrorResponse errorResponse = ErrorResponse
                            .builder(e, HttpStatus.NOT_FOUND, "language.ordinal")
                            .detailMessageArguments(Map.of("language",Map.of("ordinal",scriptOrdinal)))
                            .build();

                    return new AppException("please provided an existing language", errorResponse);
                });

        Dialect dialect = dialectRepository.findByOrdinal(ordinal)
                .orElse(Dialect.builder()
                        .sku(UUID.randomUUID())
                        .ordinal(ordinal)
                        .build());

        //dialect.getScripts().add(script);
       // dialect.getLanguages().add(language);

        dialect = dialectRepository.save(dialect);

        Text text = textService.save(script,language,dialect,ordinal,rowNum,payload);

        return dialect;
    }
}
