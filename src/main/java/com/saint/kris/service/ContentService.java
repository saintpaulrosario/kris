package com.saint.kris.service;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Text;
import com.saint.kris.repository.ContentRepository;
import com.saint.kris.repository.view.ContentViewRepository;
import com.saint.kris.web.request.ContentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ContentService {
    private final ContentRepository contentRepository;
    private final ContentViewRepository contentViewRepository;

    public List<Content> save(List<ContentRequest> requests) {
        List<Content> contents = new ArrayList<>();

        for(ContentRequest request : requests) {

            Content content = Content.builder()
                    .sku(UUID.randomUUID().toString())
                    .row(request.getRow())
                    .ordinal(request.getOrdinal())
                    .body(request.getBody())
                    .build();

            contents.add(content);
        }

       return contentRepository.saveAll(contents);
    }

    public Content save(ContentRequest request, Text text) {
        Content content = Content.builder()
                .sku(UUID.randomUUID().toString())
                .row(request.getRow())
                .ordinal(request.getOrdinal())
                .body(request.getBody())
                .text(text)
                .type(request.getType())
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
