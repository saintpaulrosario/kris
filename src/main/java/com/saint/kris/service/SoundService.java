package com.saint.kris.service;

import com.saint.kris.dao.MediumDao;
import com.saint.kris.dao.AudioDao;
import com.saint.kris.entity.Audio;
import com.saint.kris.repository.SoundRepository;
import com.saint.kris.service.facade.MediumFacade;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class SoundService extends MediumFacade<Audio, AudioDao> {
    private final SoundRepository repository;
    //private final WordFacade<Word, WordDao> wordFacade;


    @Override
    public Audio add(Integer row, Integer ordinal, byte[] content) {

        String checkSum = DigestUtils.md5DigestAsHex(content);
        Long size = (long) content.length;
        if(existsByCheckSum(checkSum)){
             return fetchEntity(ordinal).orElseThrow();
        }else {
             return fetchEntity(ordinal)
                    .orElse(repository.save(Audio.builder()
                            .size(size)
                            .ordinal(ordinal)
                            .content(content)
                            .size(size)
                            .checkSum(checkSum)
                            .build()));
        }

    }

    @Override
    public Collection<AudioDao> fetch(Collection<UUID> identifiers) {
        return List.of();
    }

    @Override
    public Collection<MediumDao> fetch() {
        return List.of();
    }

    @Override
    public Optional<AudioDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }

    @Override
    public Optional<AudioDao> fetch(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<Audio> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect) {
        //return soundRepository.fetchByOrdinalRankDialectAndType(ordinal,rank,dialect,"SOUND");
        return null;
    }

    @Override
    public Optional<Audio> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Audio> fetchEntity(UUID ordinal) {
        return Optional.empty();
    }

    @Override
    public boolean existsByCheckSum(String checkSum) {
        return repository.existsByCheckSum(checkSum);
    }
}
