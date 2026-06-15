package com.saint.kris.repository.view;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WordViewRepository extends JpaRepository<Word, Long> {
    Optional<WordDao> findBySku(String sku);
    List<WordDao> findAllProjectedBy();
}
