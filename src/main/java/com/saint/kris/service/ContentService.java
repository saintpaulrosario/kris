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
            content = fetchByOrdinalAndScript(text.getOrdinal(), script.getOrdinal()).orElseGet(() -> contentRepository.save(Content.builder()
                    .ordinal(text.getOrdinal())
                    .word(word)
                            .text(text)
                    .script(script)
                    .build()));
        } else {
            content = fetchByOrdinalScriptAndLanguage(text.getOrdinal(), script.getOrdinal(), language.getOrdinal())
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
    public Optional<Content> fetchByOrdinalAndScript(Integer ordinal, Integer script) {
        return contentRepository.findByOrdinalAndScriptAndType(ordinal,script,"EXAMPLE");
    }

    @Override
    public Optional<Content> fetchEntity(UUID sku) {
        return contentRepository.findBySkuAndType(sku,"WORD");
    }

    @Override
    public Optional<Content> fetchEntity(Integer ordinal) {
        return contentRepository.findByOrdinalAndType(ordinal,"WORD");
    }

    @Override
    public Optional<ContentDao> fetch(UUID sku) {
        return contentRepository.findProjectedBySkuAndType(sku,"WORD");
    }

    @Override
    public Optional<ContentDao> fetch(Integer ordinal) {
        return contentRepository.findProjectedByOrdinalAndType(ordinal,"WORD");
    }

    @Override
    public Collection<ContentDao> fetchAll() {
        return contentRepository.findAllProjectedByType("WORD");
    }

    @Override
    public Optional<Content> fetchByOrdinalScriptAndLanguage(Integer ordinal, Integer script, Integer language) {
        return contentRepository.findByOrdinalScriptLanguageAndType(ordinal,script,language,"WORD");
    }

}
