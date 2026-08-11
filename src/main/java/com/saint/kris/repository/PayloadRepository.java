package com.saint.kris.repository;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Payload;
import com.saint.kris.repository.facade.PayloadRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.UUID;

public interface PayloadRepository extends PayloadRepositoryFacade<Content,Payload, PayloadDao>, JpaRepository<Payload, UUID> {


    Collection<PayloadDao> findAllProjectedByContent_sku(UUID sku);

    Collection<PayloadDao> findAllProjectedByContent_text_word(UUID sku);
}
