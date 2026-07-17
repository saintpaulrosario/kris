package com.saint.kris.service;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.WordDao;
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

    @Override
    public Image add(MediaRequest request) {
        log.info("add media request for word {} with image {}",request.getWord(),request.getOrdinal());
        Word word = wordService.fetchEntity(request.getWord()).orElseThrow(()-> new RuntimeException("word not found"));
        Image image = findByCheckSum(request.getCheckSum()).orElse(fetchByOrdinalRankAndCheckSum(request.getOrdinal(), request.getRank(), request.getCheckSum())
                .orElse(Image.builder()
                        .ordinal(request.getOrdinal())
                        .contentType(request.getContentType())
                        .size(request.getSize())
                        .checkSum(request.getCheckSum())
                        .payload(request.getPayload())
                        .build()));

        image.getWords().add(word);
        image = repository.save(image);
        return image;
    }

    @Override
    public Optional<ImageDao> fetch(UUID sku) {
        return repository.findBySkuAndType(sku,"IMAGE");
    }

    @Override
    public Optional<Image> fetchByOrdinalRankAndCheckSum(Integer ordinal, Integer rank, String checkSum) {
        return repository.findByOrdinalAndRankCheckSumAndType(ordinal,rank,checkSum,"IMAGE");
    }

    @Override
    public Optional<Image> findByCheckSum(String checkSum) {
        return repository.findByCheckSum(checkSum);
    }
}
