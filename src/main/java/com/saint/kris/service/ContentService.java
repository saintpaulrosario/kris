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

    @Transactional
    public List<Content> save(List<ContentRequest> requests, Text text, Word word) {
        List<Content> contents = new ArrayList<>();

        for(ContentRequest request : requests) {

            Content content = Content.builder()
                    .sku(UUID.randomUUID().toString())
                    .row(request.getRow())
                    //.type(request.getType())
                    .ordinal(request.getOrdinal())
                    .payload(request.getPayload())
                    .text(text)
                    .word(word)
                    .build();

            contents.add(content);
        }

       return contentRepository.saveAll(contents);
    }

    @Transactional
    public Content save(ContentRequest request, Text text, Word word){
//        var content = contentRepository.findByRowAndOrdinal(request.getRow(),request.getOrdinal())
//                .orElse(Content.builder()
//                        .sku(UUID.randomUUID().toString())
//                        .row(request.getRow())
//                        .ordinal(request.getOrdinal())
//                        .build());
        List<String> types = request.getTypes().stream().map(Types::getValue).toList();
        Content content = Content.builder()
                .sku(UUID.randomUUID().toString())
                .row(request.getRow())
                //.types(types)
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
