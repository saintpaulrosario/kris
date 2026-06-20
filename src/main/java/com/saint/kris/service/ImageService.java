package com.saint.kris.service;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Word;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.ImageRepository;
import com.saint.kris.repository.view.ImageViewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ImageService {
    private final ImageRepository imageRepository;
    private final ImageViewRepository imageViewRepository;
    private final WordService wordService;

    public Optional<Image> findEntityByOrdinal(Integer ordinal) {
        return imageRepository.findByOrdinal(ordinal);
    }

    public Optional<Image> findEntityBySku(String sku) {
        return imageRepository.findBySku(sku);
    }

    public Optional<ImageDao> findByOrdinal(Integer ordinal) {
        return imageViewRepository.findProjectedByOrdinal(ordinal);
    }

    public Optional<ImageDao> findBySku(String sku) {
        return imageViewRepository.findProjectedBySku(sku);
    }

    public List<ImageDao> findByWordOrdinal(Integer wordOrdinal){
       return imageViewRepository.findProjectedByWords_Ordinal(wordOrdinal);
    }


    public Image update(Image image) {
        return imageRepository.save(image);
    }

    // fetch by image ordinal
    public Image add(MediaRequest request) {

        var exist = imageRepository.existsByOrdinal(request.getImage());

        if (exist){
            throw  new RuntimeException("image already exist");
        }

        List<Word> words = wordService.findEntitiesByOrdinals(request.getWords());

        if(words.isEmpty()){
            throw new RuntimeException("word not found for image");
        }

        Image image = Image.builder()
                .sku(UUID.randomUUID().toString())
                .row(request.getRow())
                .ordinal(request.getOrdinal())
                .size(request.getSize())
                .tags(request.getTags())
                .contentType(request.getContentType())
                .fileName(request.getFileName())
                .words(words)
                .payload(request.getPayload())
                .build();

        return  imageRepository.save(image);
    }

    public List<ImageDao> findByWordSku(String wordSku) {
        return  imageViewRepository.findProjectedByWords_Sku(wordSku);
    }
}
