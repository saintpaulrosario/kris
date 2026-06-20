package com.saint.kris.repository;

import com.saint.kris.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface WordRepository extends JpaRepository<Word, UUID> {
    Optional<Word> findByOrdinal(Integer ordinal);
}
