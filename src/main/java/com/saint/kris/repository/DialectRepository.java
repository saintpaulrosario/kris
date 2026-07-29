package com.saint.kris.repository;

import com.saint.kris.dao.DialectDao;
import com.saint.kris.entity.Dialect;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DialectRepository extends WordRepositoryFacade<Dialect, DialectDao>, JpaRepository<Dialect, UUID> {
}
