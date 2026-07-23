package com.saint.kris.repository;

import com.saint.kris.entity.Medium;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MediumRepository extends JpaRepository<Medium, UUID> {

    boolean existsByCheckSum(String checkSum);
}
