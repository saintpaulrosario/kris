package com.saint.kris.repository;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.entity.Image;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ImageRepository extends JpaRepository<Image, Long> {
    Optional<Image> findByOrdinal(Integer ordinal);
    Optional<ImageDao> findBySkuAndType(UUID sku, String type);

    Optional<Image> findByCheckSum(String checkSum);

//    @Query("select i from Image i where i.ordinal = ?1 and i.rank = ?2 and i.checkSum = ?3 and i.type = ?4")
    Optional<Image> findByOrdinalAndRankAndTypeOrCheckSum(Integer ordinal, Integer rank, String type, String checkSum);


   Optional<Image> findByOrdinalAndRankAndType(Integer ordinal, Integer rank, String image);
}
