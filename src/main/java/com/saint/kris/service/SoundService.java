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
    public Sound add(Integer row,Integer ordinal,Integer rank, byte[] payload) {

        String checkSum = DigestUtils.md5DigestAsHex(payload);
        Long size = (long) payload.length;
        if(existByCheckSum(checkSum)){
             return fetchByOrdinalAndRank(ordinal,rank).orElseThrow();
        }else {
             return fetchByOrdinalAndRank(ordinal,rank)
                    .orElse(soundRepository.save(Sound.builder()
                            .size(size)
                            .ordinal(ordinal)
                            .rank(rank)
                            .payload(payload)
                            .size(size)
                            .checkSum(checkSum)
                            .build()));
        }

    }

    @Override
    public Optional<SoundDao> fetch(UUID sku) {
        return soundRepository.findProjectedBySkuAndType(sku,"SOUND");
    }

    @Override
    public Optional<Sound> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect) {
        //return soundRepository.fetchByOrdinalRankDialectAndType(ordinal,rank,dialect,"SOUND");
        return null;
    }

    @Override
    public Optional<Sound> fetchByOrdinalAndRank(Integer ordinal, Integer rank) {
        return soundRepository.findByOrdinalAndRankAndType(ordinal,rank,"SOUND");
    }

    @Override
    public boolean existByCheckSum(String checkSum) {
        return false;
    }

}
