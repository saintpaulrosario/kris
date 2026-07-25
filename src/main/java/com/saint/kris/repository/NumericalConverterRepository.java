package com.saint.kris.repository;

import com.saint.kris.entity.NumericalConverter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface NumericalConverterRepository extends JpaRepository<NumericalConverter, UUID> {
}
