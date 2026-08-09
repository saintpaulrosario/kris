package com.saint.kris.repository;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Text;
import com.saint.kris.repository.facade.TextRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TextRepository extends TextRepositoryFacade<Text, TextDao>, JpaRepository<Text, UUID> {
}
