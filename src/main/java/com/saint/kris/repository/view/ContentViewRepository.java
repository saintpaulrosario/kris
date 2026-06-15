package com.saint.kris.repository.view;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ContentViewRepository extends JpaRepository<Content, Long> {
    List<ContentDao> findAllProjectedBy();

    Optional<ContentDao> findBySku(String sku);
}
