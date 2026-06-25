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
    private final TextService textService;
    private final TypeService typeService;
    private final ScriptService scriptService;
    private final DialectService dialectService;
    private final LanguageService languageService;
    //private final PayloadService payloadService;



    // update language, dialect list
    @Transactional
    public Content save(Word word,Text text,ContentRequest request){
        try {
            Language language = languageService.findByOrdinal(request.getLanguage()).orElse(null);
            Dialect dialect = dialectService.findByOrdinal(request.getDialect()).orElse(null);
            List<Type> types = typeService.findEntitiesByOrdinal(request.getTypes());

            Content content = contentRepository.findByOrdinal(request.getOrdinal()).orElse(null);

            if(ObjectUtils.isEmpty(content)){
                content =  Content.builder()
                        .sku(UUID.randomUUID())
                        .row(request.getRow())
                        .ordinal(request.getOrdinal())
                        .text(text)
                        .word(word)
                        .build();

                content = contentRepository.save(content);
            }
            //content.ge
            content.getLanguages().add(language);
            content.getDialects().add(dialect);
            content.getTypes().addAll(types);
            return contentRepository.save(content);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public List<ContentDao> retrieveAll() {
        return contentDaoRepository.findAllProjectedBy();
    }

    public Optional<ContentDao> retrieveBySku(String sku) {
        return contentDaoRepository.findBySku(sku);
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

    public List<ContentDao> retrieveByTextSku(String textIdentifier) {
        return contentDaoRepository.findProjectedByText_sku(textIdentifier);
    }
}
