package com.saint.kris.service;

import com.saint.kris.entity.Content;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Payload;
import com.saint.kris.entity.Sound;
import com.saint.kris.model.MediaRequest;
import com.saint.kris.repository.PayloadRepository;
import com.saint.kris.repository.SoundRepository;
import com.saint.kris.repository.dao.SoundDaoService;
import com.saint.kris.web.request.ContentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SoundService {
    private final SoundRepository soundRepository;
    private final SoundDaoService soundDaoService;
    private final PayloadRepository payloadRepository;

    public List<Sound> findEntitiesByOrdinalAndDialectOrdinals(List<Integer> soundsOrdinals, Integer dialectOrdinal) {

        return soundRepository.findAllByOrdinalInAndDialects_OrdinalIn(soundsOrdinals, Set.of(dialectOrdinal));
    }

    public Sound add(MediaRequest mediaRequest) {
        Payload payload = payloadRepository.findByScriptAndLanguageAndDialectAndTextAndContent(
                        mediaRequest.getOrdinal(),
                        mediaRequest.getScript(),
                        mediaRequest.getLanguage(),
                        mediaRequest.getDialect(),
                mediaRequest.getTarget()
                )
                .orElseThrow();

        Sound sound = soundRepository.findByOrdinal(mediaRequest.getOrdinal())
                .orElse(
                        Sound.builder()
                                .sku(UUID.randomUUID())
                               // .payload(mediaRequest.getPayload())
                                .contentType(mediaRequest.getContentType())
                                .size(mediaRequest.getSize())
                                .ordinal(mediaRequest.getOrdinal())
                                .build());

       // sound.getContents().add(content);

        return soundRepository.save(sound);
    }
}
