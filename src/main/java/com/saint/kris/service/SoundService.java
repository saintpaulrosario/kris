package com.saint.kris.service;

import com.saint.kris.entity.Sound;
import com.saint.kris.repository.SoundRepository;
import com.saint.kris.repository.dao.SoundDaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class SoundService {
    private final SoundRepository soundRepository;
    private final SoundDaoService soundDaoService;

    public List<Sound> findEntitiesByOrdinalAndDialectOrdinals(List<Integer> soundsOrdinals, Integer dialectOrdinal) {

        return soundRepository.findAllByOrdinalInAndDialects_OrdinalIn(soundsOrdinals, Set.of(dialectOrdinal));
    }
}
