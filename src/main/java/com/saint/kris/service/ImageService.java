package com.saint.kris.service;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Instrument;
import com.saint.kris.entity.Word;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.ImageRepository;
import com.saint.kris.repository.dao.ImageDaoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ImageService extends InstrumentService {
    private final ImageRepository imageRepository;
    private final BaseService services;


    public Optional<ImageDao> findByOrdinal(Integer ordinal) {
        return imageRepository.findProjectedByOrdinal(ordinal);
    }

    public Optional<ImageDao> findBySku(UUID sku) {
        return imageRepository.findProjectedBySku(sku);
    }


    public Collection<Image> add(Word word, Collection<MediaRequest> requests) {
        List<Image> images = new ArrayList<>();
        Set<String> checkSums = word.getImages().stream().map(Instrument::getCheckSum).collect(Collectors.toSet());

        if(!requests.isEmpty()){
            for (MediaRequest request : requests) {
                if(!checkSums.contains(request.getCheckSum())){
                    Image image =   imageRepository.findByOrdinalAndCheckSum(request.getOrdinal(), request.getCheckSum())
                            .orElse(Image.builder()
                                    .ordinal(request.getOrdinal())
                                    .contentType(request.getContentType())
                                    .size(request.getSize())
                                    .checkSum(request.getCheckSum())
                                    .payload(request.getPayload())
                                    .build());

                    image.getWords().add(word);

                    image = imageRepository.save(image);
                    images.add(image);
                }
            }
        }
        return images;
    }
}
