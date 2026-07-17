package com.saint.kris.service;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Medium;
import com.saint.kris.entity.Word;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.ImageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ImageService extends MediumService {
    private final ImageRepository imageRepository;
    private final WordFacade<Word, WordDao> wordService;

    public Optional<ImageDao> findByOrdinal(Integer ordinal) {
        return imageRepository.findProjectedByOrdinal(ordinal);
    }

    public Optional<ImageDao> findBySku(UUID sku) {
        return imageRepository.findProjectedBySku(sku);
    }


    @Transactional
    public Image add(MediaRequest request) {
        Word word = wordService.fetchEntity(request.getWord()).orElseThrow(()-> new RuntimeException("word not found"));
        Image image =  imageRepository.findByOrdinalAndCheckSum(request.getOrdinal(), request.getCheckSum())
                .orElse(Image.builder()
                        .ordinal(request.getOrdinal())
                        .contentType(request.getContentType())
                        .size(request.getSize())
                        .checkSum(request.getCheckSum())
                        .payload(request.getPayload())
                        .build());

        image.getWords().add(word);
        image = imageRepository.save(image);
        return image;
    }
}
