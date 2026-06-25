package com.saint.kris.service;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Word;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.ImageRepository;
import com.saint.kris.repository.dao.ImageDaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ImageService {
    private final ImageRepository imageRepository;
    private final ImageDaoRepository imageDaoRepository;


    public Optional<Image> findEntityByOrdinal(Integer ordinal) {
        return imageRepository.findByOrdinal(ordinal);
    }

    public Optional<Image> findEntityBySku(String sku) {
        return imageRepository.findBySku(sku);
    }

    public Optional<ImageDao> findByOrdinal(Integer ordinal) {
        return imageDaoRepository.findProjectedByOrdinal(ordinal);
    }

    public Optional<ImageDao> findBySku(String sku) {
        return imageDaoRepository.findProjectedBySku(sku);
    }

    public List<ImageDao> findByWordOrdinal(Integer wordOrdinal){
       return imageDaoRepository.findProjectedByWords_Ordinal(wordOrdinal);
    }


    public Image update(Image image) {
        return imageRepository.save(image);
    }


    public List<ImageDao> findByWordSku(String wordSku) {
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
        try {
            List<Image> images = new ArrayList<>();
            for(MediaRequest request : requests){
                Image image = imageRepository.findByOrdinal(request.getOrdinal()).orElse(null);
                if(ObjectUtils.isEmpty(image)){
                    image = Image.builder()
                            .sku(UUID.randomUUID())
                            .ordinal(request.getOrdinal())
                            .size(request.getSize())
                            .tags(request.getTags())
                            .contentType(request.getContentType())
                            .fileName(request.getFileName())
                            .payload(request.getPayload())
                            .build();
                }
                image.getWords().add(word);
                image = imageRepository.save(image);
                images.add(image);
            }
            return images;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
