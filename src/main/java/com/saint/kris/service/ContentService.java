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


    @Transactional
    public Content save(Word word,Text text,ContentRequest request){
        List<Text> types = textService.findEntitiesByOrdinal(request.getTypes());

        Content content = Content.builder()
                .sku(UUID.randomUUID().toString())
                .row(request.getRow())
                .types(types)
                .ordinal(request.getOrdinal())
                .payload(request.getPayload())
                .text(text)
                .word(word)
                .build();

        return contentRepository.save(content);
    }


    public List<ContentDao> retrieveAll() {
        return contentViewRepository.findAllProjectedBy();
    }

    public Optional<ContentDao> retrieveBySku(String sku) {
        return contentViewRepository.findBySku(sku);
    }
}
