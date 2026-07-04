package com.saint.kris.service;

import com.saint.kris.dao.SoundDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Payload;
import com.saint.kris.entity.Sound;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.PayloadRepository;
import com.saint.kris.repository.SoundRepository;
import com.saint.kris.repository.dao.SoundDaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class SoundService {
    private final SoundRepository soundRepository;
    private final SoundDaoService soundDaoService;
    private final PayloadRepository payloadRepository;
    private final ContentService contentService;


    public Sound add(MediaRequest mediaRequest) {
        // scrip and the language are mandatory
        Content content = contentService
                .findByOrdinalScriptLanguage(mediaRequest.getWord(), mediaRequest.getScript(),
                        mediaRequest.getLanguage()).orElseThrow() ;

        Payload payload = payloadRepository.findByOrdinalAndRankAndContent(mediaRequest.getOrdinal(),mediaRequest.getRank(),content)
                .orElseThrow();



        Sound sound = soundRepository.findByOrdinal(mediaRequest.getOrdinal())
                .orElse(Sound.builder()
                                .contentType(mediaRequest.getContentType())
                                .size(mediaRequest.getSize())
                                .ordinal(mediaRequest.getOrdinal())
                                .payload(mediaRequest.getPayload())
                                .build());

        sound.getPayloads().add(payload);
        return soundRepository.save(sound);
    }

    public Optional<SoundDao> findByOrdinal(Integer ordinal) {
        return soundRepository.findProjectedByOrdinal(ordinal);
    }

    public Optional<SoundDao> findBySku(UUID imageSku) {
        return soundRepository.findProjectedBySku(imageSku);
    }
}
