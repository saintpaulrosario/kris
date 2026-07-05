package com.saint.kris.service;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@RequiredArgsConstructor
public class ContentService {

    private final ContentRepository contentRepository;
    private final PayloadService payloadService;
    private final ElementService elementService;
    // not saving a script
    @Transactional
    public Content add(Word word,Script script, Language language, Dialect dialect, List<Integer> elements,
                        Text text, Integer row,String body, Integer rank) {
        List<Element> contentElements = elementService.findEntitiesByOrdinals(elements);
        Content content = contentRepository.findByText(text)
                .orElse(Content.builder()
                            .ordinal(text.getOrdinal())
                            .build());

        content.setWord(word);
        content.setScript(script);
        content.setLanguage(language);
        content.setText(text);
        content.getElements().addAll(contentElements);

        content = contentRepository.save(content);

        Payload payload = payloadService.add(word,null,script,language,dialect,text,content,row,body,rank);
        return content;
    }


    public List<ContentDao> retrieveAll() {
        return contentRepository.findAllProjectedBy();
    }

    public Optional<ContentDao> retrieveBySku(UUID sku) {
        var result = contentRepository.findProjectedBySku(sku);
        return result;
    }

    public List<ContentDao> retrieveByTextSku(UUID textIdentifier) {
        return contentRepository.findProjectedByText_sku(textIdentifier);
    }

    public Optional<Content> findByOrdinalScriptLanguage(Integer ordinal, Integer script, Integer language) {
        return contentRepository.findByOrdinalScriptLanguage(ordinal,script,language);
    }
}
