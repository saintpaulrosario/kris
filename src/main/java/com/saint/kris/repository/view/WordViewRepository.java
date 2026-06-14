package com.saint.kris.repository.view;

import com.saint.kris.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WordViewRepository extends JpaRepository<Word, Long> {
}
