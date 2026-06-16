package com.saint.kris.repository;

import com.saint.kris.entity.Text;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TextRepository extends JpaRepository<Text, Long> {
    Optional<Text> findByOrdinalEquals(Integer ordinal);
}
