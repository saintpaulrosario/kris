package com.saint.kris.service;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Example;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Word;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.ImageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class ImageService implements MediumFacade<Image,ImageDao> {
    private final ImageRepository repository;
    private final WordFacade<Word, WordDao> wordService;
    private final WordFacade<Example, ExampleDao> exampleService;

    //todo fix duplicate images
    @Override
    public Image add(MediaRequest request) {
        log.info("add media request for word {} with image {}",request.getWord(),request.getOrdinal());
        Word word = wordService.fetchEntity(request.getWord()).orElseThrow(()-> new RuntimeException("word not found"));

        Image image = findByRankOrdinalOrCheckSum(request.getOrdinal(),request.getRank(),request.getCheckSum())
                .orElse(Image.builder()
                        .ordinal(request.getOrdinal())
                        .contentType(request.getContentType())
                        .size(request.getSize())
                        .checkSum(request.getCheckSum())
                        .payload(request.getPayload())
                        .build());

        image.getWords().add(word);
        image = repository.save(image);
        return image;
    }

    @Override
    public Optional<ImageDao> fetch(UUID sku) {
        return repository.findBySkuAndType(sku,"IMAGE");
    }


    @Override
    public Optional<Image> findByRankOrdinalOrCheckSum(Integer ordinal, Integer rank, String checkSum) {
        return repository.findByOrdinalAndRankAndTypeOrCheckSum(ordinal,rank,"IMAGE",checkSum);
    }

    @Override
    public Image addExample(MediaRequest request) {
        log.info("add media request for word {} with image {}",request.getWord(),request.getOrdinal());
        Example word = exampleService.fetchEntity(request.getWord()).orElseThrow(()-> new RuntimeException("example not found"));
        Image image = findByRankOrdinalOrCheckSum(request.getOrdinal(),request.getRank(),request.getCheckSum())
                .orElse(Image.builder()
                        .ordinal(request.getOrdinal())
                        .contentType(request.getContentType())
                        .size(request.getSize())
                        .checkSum(request.getCheckSum())
                        .payload(request.getPayload())
                        .build());

        image.getExamples().add(word);
        image = repository.save(image);
        return image;
    }

}
