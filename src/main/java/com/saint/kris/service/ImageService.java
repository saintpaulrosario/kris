package com.saint.kris.service;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Word;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.ImageRepository;
import com.saint.kris.repository.dao.ImageDaoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class ImageService {
    private final ImageRepository imageRepository;
    private final BaseService services;


    public Optional<Image> findEntityByOrdinal(Integer ordinal) {
        return imageRepository.findByOrdinal(ordinal);
    }

    public Optional<Image> findEntityBySku(String sku) {
        return imageRepository.findBySku(sku);
    }

    public Optional<ImageDao> findByOrdinal(Integer ordinal) {
        return imageRepository.findProjectedByOrdinal(ordinal);
    }

    public Optional<ImageDao> findBySku(UUID sku) {
        return imageRepository.findProjectedBySku(sku);
    }

    public List<ImageDao> findByWordOrdinal(Integer wordOrdinal){
       return imageRepository.findProjectedByWords_Ordinal(wordOrdinal);
    }


    public Image update(Image image) {
        return imageRepository.save(image);
    }


    public List<ImageDao> findByWordSku(UUID wordSku) {
        return  imageRepository.findProjectedByWords_Sku(wordSku);
    }


    public List<ImageDao> findByOrdinals(List<Integer> ordinals) {
        return imageRepository.findProjectedByOrdinalIn(ordinals);
    }

    public List<ImageDao> findBySkus(List<String> identifiers) {
        return imageRepository.findProjectedBySkuIn(identifiers);
    }

    @Transactional
    public List<Image> save(Word word, List<MediaRequest> requests) {
        return null;
    }

    public Image add(MediaRequest request) {
        log.info("Adding image {}  for word {}", request.getOrdinal(),request.getWord());
        Word word = services.getWordService().findByOrdinalAndType(request.getWord(),"WORD")
                .orElseThrow(() -> new RuntimeException("Word not found"));
        Image image = imageRepository.findByOrdinal(request.getOrdinal())
                .orElse(Image.builder()
                        .ordinal(request.getOrdinal())
                        .payload(request.getPayload())
                        .fileName(request.getFileName())
                        .contentType(request.getContentType())
                        .build());

        image.getWords().add(word);

        return imageRepository.save(image);
    }
}
