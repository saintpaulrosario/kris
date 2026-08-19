package com.saint.kris.service;

import com.saint.kris.dao.MediumDao;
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
    private final SoundRepository repository;
    //private final WordFacade<Word, WordDao> wordFacade;


    @Override
    public Sound add(Integer row,Integer ordinal, byte[] content) {

        String checkSum = DigestUtils.md5DigestAsHex(content);
        Long size = (long) content.length;
        if(existsByCheckSum(checkSum)){
             return fetchEntity(ordinal).orElseThrow();
        }else {
             return fetchEntity(ordinal)
                    .orElse(repository.save(Sound.builder()
                            .size(size)
                            .ordinal(ordinal)
                            .content(content)
                            .size(size)
                            .checkSum(checkSum)
                            .build()));
        }

    }

    @Override
    public Collection<SoundDao> fetch(Collection<UUID> identifiers) {
        return List.of();
    }

    @Override
    public Collection<MediumDao> fetch() {
        return List.of();
    }

    @Override
    public Optional<SoundDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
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
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Sound> fetchEntity(UUID ordinal) {
        return Optional.empty();
    }

    @Override
    public boolean existsByCheckSum(String checkSum) {
        return repository.existsByCheckSum(checkSum);
    }
}
