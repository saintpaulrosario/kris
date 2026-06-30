package com.saint.kris.service;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ContentRepository;
import com.saint.kris.repository.dao.ContentDaoRepository;
import com.saint.kris.web.request.ContentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.*;

@Service
@RequiredArgsConstructor
public class ContentService {

    private final ContentRepository contentRepository;
    private final ContentDaoRepository contentDaoRepository;

    // update language, dialect list
    @Transactional
    public Content save(Script script, Text text, int ordinal, int row,String payload, int rank) {
        return contentRepository.findByOrdinalAndPayload(
                        ordinal, payload)
                .orElseGet(() -> {
                    Content content = Content.builder()
                            .sku(UUID.randomUUID())
                            .row(row)
                            .ordinal(ordinal)
                            .text(text)
                            .payload(payload)
                            .rank(rank)
                            .word(script)
                            .build();
                    return contentRepository.save(content);
                });
    }


    public List<ContentDao> retrieveAll() {
        return contentDaoRepository.findAllProjectedBy();
    }

    public Optional<ContentDao> retrieveBySku(UUID sku) {
        var result = contentDaoRepository.findBySku(sku);
        return result;
    }

    public List<ContentDao> retrieveByOrdinalAndRow(Integer ordinal, Integer row) {
        return null;
    }

    public List<ContentDao> retrieveOrdinalOrRow(Integer ordinal, Integer row) {
        return contentDaoRepository.findAllProjectedByOrdinalOrRow(ordinal, row);
    }

    public List<ContentDao> retrieveOrdinal(Integer ordinal) {
        return contentDaoRepository.findAllProjectedByOrdinal(ordinal);
    }

    public List<ContentDao> retrieveByRow(Integer row) {
        return contentDaoRepository.findAllProjectedByRow(row);
    }

    public List<ContentDao> retrieveByTextSku(UUID textIdentifier) {
        return contentDaoRepository.findProjectedByText_sku(textIdentifier);
    }


    /***
     *
     * to be used when persisting a language ***/
    @Transactional
    public Content save(Script script, Language language, Text text, Integer row, Integer ordinal, String payload) {
        Content content = contentRepository.findByOrdinalAndPayloadAndScript_ordinal(ordinal,payload,script.getOrdinal())
                .orElse(Content.builder()
                        .sku(UUID.randomUUID())
                        .row(row)
                        .ordinal(ordinal)
                        .text(text)
                        .payload(payload)
                        .word(language)
                        .build());

        content.setScript(script);
        content.getLanguages().add(language);
        return contentRepository.save(content);
    }

    @Transactional
    public Content save(
            Script script,
            Language language,
            Dialect dialect,
            Text text,
            int rowNum,
            String payload) {

        Content content = contentRepository
                .findByOrdinalAndPayload(
                        dialect.getOrdinal(),
                        payload
                ).orElse(null);

        if (ObjectUtils.isEmpty(content)) {
             content = Content.builder()
                    .sku(UUID.randomUUID())
                    .row(rowNum)
                    .ordinal(dialect.getOrdinal())
                    .text(text)
                    .word(dialect)
                    .payload(payload)
                    .build();
        }


        content.setScript(script);
        content.getLanguages().add(language);
        content.getDialects().add(dialect);

        return contentRepository.save(content);
    }
}
