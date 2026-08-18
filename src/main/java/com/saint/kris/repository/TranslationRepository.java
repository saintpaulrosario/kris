package com.saint.kris.repository;

import com.saint.kris.dao.IdentifierDao;
import com.saint.kris.dao.TranslationDao;
import com.saint.kris.entity.Translation;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.query.QueryByExampleExecutor;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TranslationRepository extends WordRepositoryFacade<Translation, TranslationDao>,
        JpaRepository<Translation, UUID> , JpaSpecificationExecutor<Translation> {

}
