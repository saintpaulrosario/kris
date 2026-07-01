package com.saint.kris.service;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ContentRepository;
import com.saint.kris.repository.dao.ContentDaoRepository;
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
    private final PayloadService payloadService;
    // not saving a script
    @Transactional
    public Content add(Word word,Script script, Language language, Dialect dialect,
                        Text text, Integer row,String body, Integer rank) {

        Integer textOrdinal = text.getOrdinal();
        Integer scriptOrdinal = script.getOrdinal();
        Integer languageOrdinal = language.getOrdinal();

        Content content = contentRepository
                .findEntityByIdentifier(textOrdinal, scriptOrdinal,languageOrdinal)
                .orElse(Content.builder()
                            .sku(UUID.randomUUID())
                            .ordinal(textOrdinal)
                            .script(script)
                            .build());

        Payload payload = payloadService.add(word,script,language,dialect,text,content,row,body,rank);
        return content;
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

    public Optional<Content> findByOrdinalAndRankAndScriptAndDialect(Integer target, Integer rank, Integer script,Integer dialect) {
        return contentRepository.findByOrdinalAndRankAndScript_OrdinalAndDialects_Ordinal(target,rank,script,dialect);
    }

    public Optional<Content> findByOrdinalAndRankAndScriptAndDialect(Integer target, Integer rank, Integer script, Integer dialect, Integer language) {
        return contentRepository.findByyOrdinalRankScriptLanguageDialect(target,rank,script,dialect,language);
    }
}
