package com.saint.kris.repository.view;

import com.saint.kris.dao.LanguageDao;
import com.saint.kris.entity.Language;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LanguageViewRepository extends JpaRepository<Language, Long> {
    List<LanguageDao> findAllProjectedBy();
}
