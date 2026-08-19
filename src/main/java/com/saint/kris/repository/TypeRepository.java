package com.saint.kris.repository;

import com.saint.kris.dao.TypeDao;
import com.saint.kris.entity.Type;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TypeRepository extends WordRepositoryFacade<Type, TypeDao>, JpaRepository<Type, UUID> {
}
