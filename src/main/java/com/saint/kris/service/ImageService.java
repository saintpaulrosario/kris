package com.saint.kris.service;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Example;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Sound;
import com.saint.kris.entity.Word;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.ImageRepository;
import com.saint.kris.repository.MediumRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import org.springframework.util.ObjectUtils;

import java.util.*;

@Service
@Slf4j
public class ImageService extends MediumFacade<Image,ImageDao> {
    private final ImageRepository repository;
    private final WordFacade<Word, WordDao> wordService;
    private final WordFacade<Example, ExampleDao> exampleService;

    public ImageService(ImageRepository repository, WordFacade<Word, WordDao> wordService,
                        MediumRepository mediumRepository,
                        WordFacade<Example, ExampleDao> exampleService) {
        super(mediumRepository);
        this.repository = repository;
        this.wordService = wordService;
        this.exampleService = exampleService;
    }


    @Override
    public Optional<ImageDao> fetch(UUID sku) {
        return repository.findBySkuAndType(sku,"IMAGE");
    }


    @Override
    public Optional<Image> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect) {
        throw new RuntimeException("operation not feasible");
    }

    @Override
    public Optional<Image> fetchByOrdinalAndRank(Integer ordinal, Integer rank) {
        return repository.findByOrdinalAndRank(ordinal,rank);
    }

    @Override
    public Image add(Integer row, Integer ordinal, Integer rank, byte[] payload) {
        if(ObjectUtils.isEmpty(payload)){
            throw new RuntimeException("image payload is empty");
        }
        String checkSum = DigestUtils.md5DigestAsHex(payload);

        if(existByCheckSum(checkSum)){
            return fetchByOrdinalAndRank(ordinal,rank).orElseThrow();
        }
        Long size = (long) payload.length;
        return fetchByOrdinalAndRank(ordinal,rank)
                .orElseGet(()-> repository.save(Image.builder()
                        .ordinal(ordinal)
                        .row(row)
                        .rank(rank)
                        .size(size)
                        .checkSum(checkSum)
                        .payload(payload)
                        .build()));
    }

}
