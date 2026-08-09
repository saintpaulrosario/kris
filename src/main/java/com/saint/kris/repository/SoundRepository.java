package com.saint.kris.repository;

import com.saint.kris.dao.SoundDao;
import com.saint.kris.entity.Sound;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SoundRepository extends MediumRepositoryFacade<Sound,SoundDao>, JpaRepository<Sound, UUID> {

}