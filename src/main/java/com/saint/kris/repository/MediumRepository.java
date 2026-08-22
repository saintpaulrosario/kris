package com.saint.kris.repository;

import com.saint.kris.dao.MediumDao;
import com.saint.kris.entity.Medium;
import com.saint.kris.repository.facade.MediumRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.UUID;

public interface MediumRepository extends MediumRepositoryFacade<Medium, MediumDao> {

}
