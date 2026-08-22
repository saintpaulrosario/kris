package com.saint.kris.repository;

import com.saint.kris.dao.AudioDao;
import com.saint.kris.entity.Audio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SoundRepository extends MediumRepositoryFacade<Audio, AudioDao>, JpaRepository<Audio, UUID> {

}