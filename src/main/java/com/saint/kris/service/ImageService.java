package com.saint.kris.service;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.entity.Image;
import com.saint.kris.repository.ImageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import org.springframework.util.ObjectUtils;

import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class ImageService extends MediumFacade<Image,ImageDao> {
    private final ImageRepository repository;
    //private final WordFacade<Word, WordDao> wordService;
    //private final WordFacade<Example, ExampleDao> exampleService;

    @Override
    public Image add(Integer row, Integer ordinal, byte[] payload) {
        if(ObjectUtils.isEmpty(payload)){
            throw new RuntimeException("image payload is empty");
        }
        String checkSum = DigestUtils.md5DigestAsHex(payload);

        if(existsByCheckSum(checkSum)){
            return fetchEntity(ordinal).orElseThrow();
        }
        Long size = (long) payload.length;
        return fetchEntity(ordinal)
                .orElseGet(()-> repository.save(Image.builder()
                        .ordinal(ordinal)
                        .size(size)
                        .checkSum(checkSum)
                        .payload(payload)
                        .build()));
    }

    @Override
    public Optional<ImageDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Optional<ImageDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }


    @Override
    public Optional<Image> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect) {
        throw new RuntimeException("operation not feasible");
    }

    @Override
    public Optional<Image> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Image> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }


    @Override
    public boolean existsByCheckSum(String checkSum) {
        return repository.existsByCheckSum(checkSum);
    }

}
