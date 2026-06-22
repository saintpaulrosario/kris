package com.saint.kris.repository.view;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.entity.Image;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ImageViewRepository extends JpaRepository<Image, UUID> {

    Optional<ImageDao> findProjectedByOrdinal(Integer ordinal);

    Optional<ImageDao> findProjectedBySku(String sku);

    List<ImageDao> findProjectedByWords_Ordinal(Integer wordOrdinal);

    List<ImageDao> findProjectedByWords_Sku(String wordSku);

    List<ImageDao> findProjectedByOrdinalIn(List<Integer> ordinals);

    List<ImageDao> findProjectedBySkuIn(List<String> skus);
}
