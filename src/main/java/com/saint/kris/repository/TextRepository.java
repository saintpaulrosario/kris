package com.saint.kris.repository;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Text;
import com.saint.kris.repository.facade.TextRepositoryFacade;

public interface TextRepository extends TextRepositoryFacade<Text, TextDao> {
}
