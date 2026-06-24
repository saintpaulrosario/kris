package com.saint.kris.repository.dao;

import com.saint.kris.entity.Language;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LanguageDaoRepository extends JpaRepository<Language, UUID> {
}
