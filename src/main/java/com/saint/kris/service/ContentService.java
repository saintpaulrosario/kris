package com.saint.kris.service;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ContentRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Getter
public class ContentService extends ContentFacade {
    private final ContentRepository contentRepository;

    public ContentService(BaseService services,ContentRepository contentRepository) {
        super(services);
        this.contentRepository = contentRepository;
    }

    @Override
    public Content add(Word word,Script script, Language language, Dialect dialect,
                        Text text, Integer row,String body, Integer rank) {

        Content content = contentRepository.findByTextAndLanguage(text,language)
                .orElse(Content.builder()
                            .ordinal(text.getOrdinal())
                            .build());

        content.setWord(word);
        content.setScript(script);
        content.setLanguage(language);
        content.setText(text);

        content = contentRepository.save(content);

        Payload payload = getServices().getPayloadService().add(word,script,language,dialect,text,content,row,body,rank);
        return content;
    }

    @Override
    public Content findByOrdinalScriptLanguage(Integer ordinal, Integer script, Integer language) {
        return contentRepository.findByOrdinalScriptLanguage(ordinal,script,language);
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

}
