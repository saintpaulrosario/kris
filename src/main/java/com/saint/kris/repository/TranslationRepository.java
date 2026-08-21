package com.saint.kris.repository;

import com.saint.kris.dao.TranslationDao;
import com.saint.kris.entity.Translation;
import com.saint.kris.repository.facade.WordRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface TranslationRepository extends WordRepository<Translation, TranslationDao> {

}
