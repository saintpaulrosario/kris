package com.saint.kris.service;

import com.saint.kris.dao.ExampleDao;
import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Example;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Word;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.ImageRepository;
import com.saint.kris.repository.MediumRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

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

    //todo fix duplicate images
    @Override
    public Image add(MediaRequest request) {
        log.info("add media request for word {} with image {}",request.getWord(),request.getOrdinal());
        boolean exist = existByCheckSum(request.getCheckSum());

        if(exist){
            Image image = fetchByOrdinalAndRank(request.getOrdinal(),request.getRank()).orElseThrow();
            return image;
        }
        Image image = fetchByOrdinalAndRank(request.getOrdinal(),request.getRank())
                .orElseGet(()-> repository.save(Image.builder()
                        .ordinal(request.getOrdinal())
                                .row(request.getRow())
                        .size(request.getSize())
                        .checkSum(request.getCheckSum())
                        .payload(request.getPayload())
                        .build()));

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
    public Optional<Image> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect) {
        throw new RuntimeException("operation not feasible");
    }

    @Override
    public Optional<Image> fetchByOrdinalAndRank(Integer ordinal, Integer rank) {
        return repository.findByOrdinalAndRankAndType(ordinal,rank,"IMAGE");
    }

}
