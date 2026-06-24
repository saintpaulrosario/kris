package com.saint.kris.repository.dao;

import com.saint.kris.entity.Payload;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PayloadDaoRepository extends JpaRepository<Payload, UUID> {
}
