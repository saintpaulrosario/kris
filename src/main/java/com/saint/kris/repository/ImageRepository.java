package com.saint.kris.repository;

import com.saint.kris.dao.ImageDao;
import com.saint.kris.entity.Image;
import com.saint.kris.repository.facade.MediumRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ImageRepository extends MediumRepositoryFacade<Image,ImageDao>{

}
