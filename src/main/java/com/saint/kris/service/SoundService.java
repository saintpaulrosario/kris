package com.saint.kris.service;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.dao.SoundDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Payload;
import com.saint.kris.entity.Sound;
import com.saint.kris.entity.Word;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.SoundRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class SoundService implements MediumFacade<Sound,SoundDao>{
    private final SoundRepository soundRepository;
    private final PayloadFacade<Payload, PayloadDao> payloadFacade;
    private final WordFacade<Word, WordDao> wordFacade;

    @Override
    public Sound add(MediaRequest mediaRequest) {

        Integer ordinal = mediaRequest.getOrdinal();
        Integer rank = mediaRequest.getRank();
        Integer language = mediaRequest.getLanguage();
        Integer dialect = mediaRequest.getDialect();
        Integer word = mediaRequest.getWord();
        Integer wordRank = mediaRequest.getWordRank();

        log.info("add sound request ordinal {} rank {} language {} dialect {} for word {} with rank {} ",
                ordinal,rank,
                language, dialect,word,wordRank);


        Payload payload = payloadFacade.fetchByOrdinalRankLanguageAndDialect(word,wordRank,language,dialect).orElseThrow();
        Word dialectEntity = wordFacade.fetchEntity(dialect).orElseThrow();
        Word languageEntity = wordFacade.fetchEntity(language).orElseThrow();


        Sound sound = findByRankOrdinalOrCheckSum(mediaRequest.getOrdinal(),mediaRequest.getRank(), mediaRequest.getCheckSum())
                .orElse(Sound.builder()
                        .contentType(mediaRequest.getContentType())
                        .size(mediaRequest.getSize())
                        .ordinal(mediaRequest.getOrdinal())
                        .rank(rank)
                        .payload(mediaRequest.getPayload())
                        .checkSum(mediaRequest.getCheckSum())
                        .build());

        sound.getDialects().add(dialectEntity);
        sound.getLanguages().add(languageEntity);
        sound.getPayloads().add(payload);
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
    public Sound addExample(MediaRequest mediaRequest) {
        return null;
    }


}
