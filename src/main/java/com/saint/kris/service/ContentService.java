package com.saint.kris.service;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import com.saint.kris.repository.ContentRepository;
import lombok.Getter;
import lombok.NonNull;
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
    public Content add(@NonNull Word word, @NonNull Word script, Word language, Word dialect,
                       Text text, Integer row, String body, Integer rank, Integer root, Types type) {
        Content content;
        if (Types.SCRIPT.equals(type)) {
            content = contentRepository.findByOrdinalAndScript(text.getOrdinal(), script.getOrdinal()).orElseGet(() -> contentRepository.save(Content.builder()
                    .ordinal(text.getOrdinal())
                    .word(word)
                            .text(text)
                    .script(script)
                    .build()));
        } else {
            content = findByOrdinalScriptAndLanguage(text.getOrdinal(), script.getOrdinal(), language.getOrdinal())
                    .orElseGet(() -> contentRepository.save(Content.builder()
                            .ordinal(text.getOrdinal())
                            .word(word)
                                    .text(text)
                            .script(script)
                            .language(language)
                            .build()));
        }

       Payload payload =  getServices().getPayloadService().add(word,script,language,dialect,text,content,row,body,rank,root,type);
        content.getPayloads().add(payload);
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
