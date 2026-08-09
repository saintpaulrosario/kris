package com.saint.kris.service;

import com.saint.kris.dao.SoundDao;
import com.saint.kris.entity.Sound;
import com.saint.kris.repository.SoundRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class SoundService extends MediumFacade<Sound,SoundDao>{
    private final SoundRepository soundRepository;
    //private final WordFacade<Word, WordDao> wordFacade;


    @Override
    public Sound add(Integer row,Integer ordinal, byte[] payload) {

        String checkSum = DigestUtils.md5DigestAsHex(payload);
        Long size = (long) payload.length;
        if(existsByCheckSum(checkSum)){
             return fetchEntity(ordinal).orElseThrow();
        }else {
             return fetchEntity(ordinal)
                    .orElse(soundRepository.save(Sound.builder()
                            .size(size)
                            .ordinal(ordinal)
                            .payload(payload)
                            .size(size)
                            .checkSum(checkSum)
                            .build()));
        }

    }

    @Override
    public Optional<SoundDao> fetch(UUID sku) {
        return soundRepository.findProjectedBySku(sku);
    }

    @Override
    public Optional<SoundDao> fetch(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<Sound> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect) {
        //return soundRepository.fetchByOrdinalRankDialectAndType(ordinal,rank,dialect,"SOUND");
        return null;
    }

    @Override
    public Optional<Sound> fetchEntity(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<Sound> fetchEntity(UUID ordinal) {
        return Optional.empty();
    }

    @Override
    public boolean existsByCheckSum(String checkSum) {
        return soundRepository.existsByCheckSum(checkSum);
    }
}
