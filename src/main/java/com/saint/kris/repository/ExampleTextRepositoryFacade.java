package com.saint.kris.repository;

import com.saint.kris.dao.ExampleTextDao;
import com.saint.kris.entity.ExampleText;
import com.saint.kris.repository.facade.TextRepositoryFacade;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;

public interface ExampleTextRepositoryFacade extends TextRepositoryFacade<ExampleText, ExampleTextDao> {


    @Override
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    <S extends ExampleText> S save(S entity);

}
