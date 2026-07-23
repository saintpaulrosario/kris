package com.saint.kris.service;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.dao.SoundDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Payload;
import com.saint.kris.entity.Sound;
import com.saint.kris.entity.Word;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.MediumRepository;
import com.saint.kris.repository.SoundRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class SoundService extends MediumFacade<Sound,SoundDao>{
    private final SoundRepository soundRepository;
    private final WordFacade<Word, WordDao> wordFacade;

    public SoundService(SoundRepository soundRepository, WordFacade<Word, WordDao> wordFacade, MediumRepository mediumRepository) {
        super(mediumRepository);
        this.soundRepository = soundRepository;
        this.wordFacade = wordFacade;
    }

    @Override
    public Sound add(MediaRequest mediaRequest) {

        Integer ordinal = mediaRequest.getOrdinal();
        Integer rank = mediaRequest.getRank();
        Integer dialect = mediaRequest.getDialect();
//
//        log.info("add sound request ordinal {} rank {} language {} dialect {} for word {} with rank {} ",
//                ordinal,rank,
//                language, dialect,word,wordRank);

//        Payload payload = payloadFacade.fetchByOrdinalRankLanguageAndDialect(word,wordRank,language,dialect).orElseThrow();
            Word dialectEntity = wordFacade.fetchEntity(dialect).orElseThrow();

        Sound sound = findByRankOrdinalOrCheckSum(mediaRequest.getOrdinal(),mediaRequest.getRank(), mediaRequest.getCheckSum())
                .orElse(Sound.builder()
                        .size(mediaRequest.getSize())
                        .ordinal(ordinal)
                        .rank(rank)
                        .payload(mediaRequest.getPayload())
                        .checkSum(mediaRequest.getCheckSum())
                        .build());

        sound.getDialects().add(dialectEntity);
        return soundRepository.save(sound);
    }

    @Override
    public Optional<SoundDao> fetch(UUID sku) {
        return soundRepository.findProjectedBySkuAndType(sku,"SOUND");
    }

    @Override
    public Optional<Sound> findByRankOrdinalOrCheckSum(Integer ordinal, Integer rank, String checkSum) {
        return soundRepository.findByOrdinalAndRankAndTypeOrCheckSum(ordinal,rank,"SOUND",checkSum);
    }

    @Override
    public Optional<Sound> fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect) {
        return Optional.empty();
    }

    @Override
    public Optional<Sound> fetchByOrdinalAndRank(Integer ordinal, Integer rank) {
        return soundRepository.findByOrdinalAndRankAndType(ordinal,rank,"SOUND");
    }

}
