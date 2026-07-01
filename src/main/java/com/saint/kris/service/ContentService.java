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
    // not saving a script
    @Transactional
    public Content add(Word word,Script script, Language language, Dialect dialect,
                        Text text, Integer row,String payload, Integer rank) {

        Content content = contentRepository
                .findByOrdinalAndPayloadAndScript_ordinal(text.getOrdinal(), payload,script.getOrdinal())
                .orElse(Content.builder()
                            .sku(UUID.randomUUID())
                            .row(row)
                            .ordinal(text.getOrdinal())
                            .text(text)
                            .payload(payload)
                            .script(script)
                            .word(word)
                            .rank(rank)
                            .build());

        if(!ObjectUtils.isEmpty(language)){
            content.getLanguages().add(language);
        }
        if(!ObjectUtils.isEmpty(dialect)){
            content.getDialects().add(dialect);
        }
        return contentRepository.save(content);
    }


    public List<ContentDao> retrieveAll() {
        return contentDaoRepository.findAllProjectedBy();
    }

    public Optional<ContentDao> retrieveBySku(UUID sku) {
        var result = contentDaoRepository.findBySku(sku);
        return result;
    }

    public List<ContentDao> retrieveByTextSku(UUID textIdentifier) {
        return contentDaoRepository.findProjectedByText_sku(textIdentifier);
    }
}
