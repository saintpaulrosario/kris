package com.saint.kris.service;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.dao.MediumDao;
import com.saint.kris.entity.Image;
import com.saint.kris.repository.ImageRepository;
import com.saint.kris.service.facade.MediumFacade;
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

    @Override
    public Image add(Integer row, Integer ordinal, byte[] content) {
        if(ObjectUtils.isEmpty(content)){
            throw new RuntimeException("image content is empty");
        }
        String checkSum = DigestUtils.md5DigestAsHex(content);

        if(existsByCheckSum(checkSum)){
            return fetchEntity(ordinal).orElseThrow();
        }
        Long size = (long) content.length;
        return fetchEntity(ordinal)
                .orElseGet(()-> repository.save(Image.builder()
                        .ordinal(ordinal)
                        .size(size)
                        .checkSum(checkSum)
                        .content(content)
                        .build()));
    }

    @Override
    public Collection<ImageDao> fetch(Collection<UUID> identifiers) {
        return List.of();
    }

    @Override
    public Collection<MediumDao> fetch() {
        return List.of();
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
