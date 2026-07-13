package com.saint.kris.service;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.ContentRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.*;

@Service
@Getter
public class ContentService extends ContentFacade<Content,ContentDao> {
    private final ContentRepository contentRepository;

    public ContentService(BaseService services,ContentRepository contentRepository) {
        super(services);
        this.contentRepository = contentRepository;
    }

    @Override
    public Content add(Word word,Word script, Word language, Word dialect,
                        Text text, Integer row,String body, Integer rank,Integer root) {
        Content content;
        if(ObjectUtils.isEmpty(language)){
            content = contentRepository.findByOrdinalAndScript(text.getOrdinal(),script.getOrdinal()).orElse(null);

        }else{
            content = findByOrdinalScriptAndLanguage(text.getOrdinal(),script.getOrdinal(),language.getOrdinal())
                    .orElse(null);
        }

        if(ObjectUtils.isEmpty(content)){
            content = Content.builder()
                    .ordinal(text.getOrdinal())
                    .build();
        }

        content.setWord(word);
        content.setScript(script);
        content.setLanguage(language);
        content.setText(text);

        content = contentRepository.save(content);

        Payload payload = getServices().getPayloadService().add(word,script,language,dialect,text,content,row,body,rank,root);
        return content;
    }

    @Override
    public Optional<Content> findByOrdinalScriptAndLanguage(Integer ordinal, Integer script, Integer language) {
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
