package com.saint.kris.repository.dao;

import com.saint.kris.entity.Dialect;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DialectDaoRepository extends JpaRepository<Dialect, UUID> {
}
