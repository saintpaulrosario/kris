package com.saint.kris.service;

import com.saint.kris.dao.MediumDao;
import com.saint.kris.dao.AudioDao;
import com.saint.kris.entity.Audio;
import com.saint.kris.repository.AudioRepository;
import com.saint.kris.repository.facade.MediumRepositoryFacade;
import com.saint.kris.service.facade.MediumServiceFacade;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.*;

@Service
@Slf4j
public class AudioService extends MediumServiceFacade<Audio, AudioDao> {
    private final AudioRepository repository;

    public AudioService(AudioRepository repository) {
        super(repository);
        this.repository = repository;
    }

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
}
