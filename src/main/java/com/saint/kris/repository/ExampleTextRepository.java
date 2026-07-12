package com.saint.kris.repository;

import com.saint.kris.entity.ExampleText;
import com.saint.kris.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ExampleTextRepository extends JpaRepository<ExampleText, UUID> {
    Optional<ExampleText> findByWord(Word word);
}
