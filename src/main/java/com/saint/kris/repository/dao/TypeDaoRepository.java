package com.saint.kris.repository.dao;

import com.saint.kris.entity.Type;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TypeDaoRepository extends JpaRepository<Type, UUID> {
}
