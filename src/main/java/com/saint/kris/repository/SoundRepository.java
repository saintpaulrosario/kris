package com.saint.kris.repository;

import com.saint.kris.dao.SoundDao;
import com.saint.kris.entity.Image;
import com.saint.kris.entity.Sound;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SoundRepository extends JpaRepository<Sound, UUID> {
    Optional<Sound> findByOrdinal(Integer ordinal);

    Optional<SoundDao> findProjectedByOrdinal(Integer ordinal);

    Optional<SoundDao> findProjectedBySku(UUID imageSku);

    Optional<Sound> findByOrdinalAndRankAndTypeOrCheckSum(Integer ordinal, Integer rank, String type, String checkSum);

    boolean existsByCheckSum(String checkSum);

    Optional<SoundDao> findProjectedBySkuAndType(UUID sku, String sound);

    Optional<Sound> findByOrdinalAndRankAndType(Integer ordinal, Integer rank, String sound);
}
