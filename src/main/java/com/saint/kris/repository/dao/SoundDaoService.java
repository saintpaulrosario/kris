package com.saint.kris.repository.dao;

import com.saint.kris.entity.Audio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SoundDaoService extends JpaRepository<Audio, UUID> {
}
