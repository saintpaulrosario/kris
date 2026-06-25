package com.saint.kris.service;

import com.saint.kris.entity.Payload;
import com.saint.kris.entity.Sound;
import com.saint.kris.model.MediaRequest;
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

    public List<Sound> findEntitiesByOrdinalAndDialectOrdinals(List<Integer> soundsOrdinals, Integer dialectOrdinal) {

        return soundRepository.findAllByOrdinalInAndDialects_OrdinalIn(soundsOrdinals, Set.of(dialectOrdinal));
    }

    @Transactional
    public List<Sound> save(Payload payload, ContentRequest request) {
        try {
            List<Sound> sounds = new ArrayList<>();

            for(MediaRequest req: request.getSounds()){
                Sound sound = soundRepository.findByOrdinal(req.getOrdinal()).orElse(null);
                if (ObjectUtils.isEmpty(sound)) {
                    sound = Sound.builder()
                            .sku(UUID.randomUUID())
                            .payload(req.getPayload())
                            .size(req.getSize())
                            .ordinal(req.getOrdinal())
                            .contentType(req.getContentType())
                            .build();
                }
                sound.getDialects().add(payload.getDialect());
                sound.getPayloads().add(payload);
                sound = soundRepository.save(sound);
                sounds.add(sound);
            }
            return sounds;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
