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
@RequiredArgsConstructor
@Slf4j
public class ImageService {
    private final ImageRepository imageRepository;
    private final ImageDaoRepository imageDaoRepository;
    private final WordService wordService;


    public Optional<Image> findEntityByOrdinal(Integer ordinal) {
        return imageRepository.findByOrdinal(ordinal);
    }

    public Optional<Image> findEntityBySku(String sku) {
        return imageRepository.findBySku(sku);
    }

    public Optional<ImageDao> findByOrdinal(Integer ordinal) {
        return imageDaoRepository.findProjectedByOrdinal(ordinal);
    }

    public Optional<ImageDao> findBySku(UUID sku) {
        return imageDaoRepository.findProjectedBySku(sku);
    }

    public List<ImageDao> findByWordOrdinal(Integer wordOrdinal){
       return imageDaoRepository.findProjectedByWords_Ordinal(wordOrdinal);
    }


    public Image update(Image image) {
        return imageRepository.save(image);
    }


    public List<ImageDao> findByWordSku(UUID wordSku) {
        return  imageDaoRepository.findProjectedByWords_Sku(wordSku);
    }


    public List<ImageDao> findByOrdinals(List<Integer> ordinals) {
        return imageDaoRepository.findProjectedByOrdinalIn(ordinals);
    }

    public List<ImageDao> findBySkus(List<String> identifiers) {
        return imageDaoRepository.findProjectedBySkuIn(identifiers);
    }

    @Transactional
    public List<Image> save(Word word, List<MediaRequest> requests) {
        return null;
    }

    public Image add(MediaRequest request) {
        log.info("Adding image {}  for word {}", request.getOrdinal(),request.getWord());
        Word word = wordService.findByOrdinalAndType(request.getWord(),"WORD")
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
