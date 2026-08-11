package com.saint.kris.repository;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Text;
import com.saint.kris.repository.facade.ContentRepositoryFacade;
import com.saint.kris.service.ContentFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.UUID;

public interface ContentRepository extends ContentRepositoryFacade<Content, ContentDao>, JpaRepository<Content, UUID> {
    Collection<ContentDao> findAllProjectedByText_sku(UUID sku);
}
