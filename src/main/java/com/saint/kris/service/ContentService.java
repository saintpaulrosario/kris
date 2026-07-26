package com.saint.kris.service;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import com.saint.kris.repository.ContentRepository;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
    public Content add(Word word, Word script,
                       Text text, Integer row, String body) {

        return fetchByOrdinalAndScript(text.getOrdinal(), script.getOrdinal())
                .orElseGet(() -> contentRepository.save(Content.builder()
                        .ordinal(text.getOrdinal())
                        .word(word)
                        .text(text)
                        .script(script)
                        .build()));

    }

    @Override
    public Optional<Content> fetchByOrdinalAndScript(Integer ordinal, Integer script) {
        return contentRepository.findByOrdinalAndScriptAndType(ordinal,script,"WORD");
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
       // return contentRepository.findAllProjectedByType("WORD");
        return null;
    }

    @Override
    public Page<ContentDao> fetchAll(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        return contentRepository.findAllProjectedByType(pageable,"WORD");
    }

    @Override
    public Optional<Content> fetchByOrdinalScriptAndLanguage(Integer ordinal, Integer script, Integer language) {
        return contentRepository.findByOrdinalScriptLanguageAndType(ordinal,script,language,"WORD");
    }

}
