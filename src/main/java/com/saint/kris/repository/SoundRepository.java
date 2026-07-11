package com.saint.kris.repository;

import com.saint.kris.dao.SoundDao;
import com.saint.kris.entity.Sound;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SoundRepository extends JpaRepository<Sound, UUID> {
    Optional<Sound> findByOrdinal(Integer ordinal);

    Optional<SoundDao> findProjectedByOrdinal(Integer ordinal);

    Optional<SoundDao> findProjectedBySku(UUID imageSku);

    Optional<Sound> findByOrdinalAndCheckSum(Integer ordinal, String checkSum);


    Optional<Sound> findByCheckSumOrOrdinal(String checkSum,Integer ordinal);

    boolean existsByCheckSum(String checkSum);
}
