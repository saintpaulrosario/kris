package com.saint.kris.repository;

import com.saint.kris.dao.AudioDao;
import com.saint.kris.entity.Audio;
import com.saint.kris.repository.facade.MediumRepositoryFacade;

public interface AudioRepository extends MediumRepositoryFacade<Audio, AudioDao>{

}