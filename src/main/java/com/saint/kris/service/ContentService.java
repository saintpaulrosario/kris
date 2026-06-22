package com.saint.kris.service;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.model.Types;
import com.saint.kris.repository.ContentRepository;
import com.saint.kris.repository.view.ContentViewRepository;
import com.saint.kris.web.request.ContentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@RequiredArgsConstructor
public class ContentService {

    private final ContentRepository contentRepository;
    private final ContentViewRepository contentViewRepository;
    private final TextService textService;


    // update language, dialect list
    @Transactional
    public Content save(Word word,Text text,ContentRequest request){
        List<Text> types = textService.findEntitiesByOrdinal(request.getTypes());
        Text language = textService.findByOrdinal(request.getLanguage()).orElse(null);
        Text dialect = textService.findByOrdinal(request.getDialect()).orElse(null);
        Text script = textService.findByOrdinal(request.getScript()).orElse(null);

        Content content = contentRepository.findByOrdinalAndPayload(request.getOrdinal(),request.getPayload()).
                orElse(Content.builder()
                        .sku(UUID.randomUUID().toString())
                        .row(request.getRow())
                        .types(types)
                        .ordinal(request.getOrdinal())
                        .payload(request.getPayload())
                        .script(script)
                        .text(text)
                        .word(word)
                        .build());

        content.getLanguages().add(language);
        content.getDialects().add(dialect);
        content.getTypes().addAll(types);
        return contentRepository.save(content);
    }


    public List<ContentDao> retrieveAll() {
        return contentViewRepository.findAllProjectedBy();
    }

    public Optional<ContentDao> retrieveBySku(String sku) {
        return contentViewRepository.findBySku(sku);
    }

    public List<ContentDao> retrieveByOrdinalAndRow(Integer ordinal, Integer row) {
        return null;
    }

    public List<ContentDao> retrieveOrdinalOrRow(Integer ordinal, Integer row) {
        return contentViewRepository.findAllProjectedByOrdinalOrRow(ordinal, row);
    }

    public List<ContentDao> retrieveOrdinal(Integer ordinal) {
        return contentViewRepository.findAllProjectedByOrdinal(ordinal);
    }

    public List<ContentDao> retrieveByRow(Integer row) {
        return contentViewRepository.findAllProjectedByRow(row);
    }

    public List<ContentDao> retrieveByTextSku(String textIdentifier) {
        return contentViewRepository.findProjectedByText_sku(textIdentifier);
    }
}
