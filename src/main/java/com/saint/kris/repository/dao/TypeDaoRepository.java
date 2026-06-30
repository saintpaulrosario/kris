package com.saint.kris.repository.dao;

import com.saint.kris.entity.Element;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TypeDaoRepository extends JpaRepository<Element, UUID> {
}
