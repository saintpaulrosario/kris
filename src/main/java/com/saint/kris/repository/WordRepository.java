package com.saint.kris.repository;

import com.saint.kris.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WordRepository extends JpaRepository<Word, Long> {
    Optional<Word> findByTexts_OrdinalIs(Integer ordinal);
}
