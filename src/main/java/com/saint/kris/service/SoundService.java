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
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.*;

@Service
@RequiredArgsConstructor
public class SoundService {
    private final SoundRepository soundRepository;
    private final BaseService services;


    public Sound add(MediaRequest mediaRequest) {
        // scrip and the language are mandatory
        Content content = services.getContentService()
                .findByOrdinalScriptLanguage(mediaRequest.getWord(), mediaRequest.getScript(),
                        mediaRequest.getLanguage()).orElseThrow() ;

        Sound sound = soundRepository.findByOrdinal(mediaRequest.getOrdinal())
                .orElse(Sound.builder()
                        .contentType(mediaRequest.getContentType())
                        .size(mediaRequest.getSize())
                        .ordinal(mediaRequest.getOrdinal())
                        .payload(mediaRequest.getPayload())
                        .build());

        for(Payload payload : content.getPayloads()){
            if (payload.getRank() == mediaRequest.getRank()){
                sound.getPayloads().add(payload);
            }
        }

        return soundRepository.save(sound);
    }

    public Optional<SoundDao> findByOrdinal(Integer ordinal) {
        return soundRepository.findProjectedByOrdinal(ordinal);
    }

    public Optional<SoundDao> findBySku(UUID imageSku) {
        return soundRepository.findProjectedBySku(imageSku);
    }

    @Transactional
    public Collection<Sound> add(Collection<MediaRequest> requests, Payload payload) {
        List<Sound> results = new ArrayList<>();
        if (!ObjectUtils.isEmpty(requests)){
            for(MediaRequest sound : requests){
                Sound result =  soundRepository.findByOrdinal(sound.getOrdinal())
                        .orElse(Sound.builder()
                                .contentType(sound.getContentType())
                                .size(sound.getSize())
                                .payload(sound.getPayload())
                                .ordinal(sound.getOrdinal()).build());
                result.getPayloads().add(payload);
                result = soundRepository.save(result);
                results.add(result);
            }
        }
        return results;
    }
}
