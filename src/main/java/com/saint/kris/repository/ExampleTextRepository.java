package com.saint.kris.repository;

import com.saint.kris.dao.ExampleTextDao;
import com.saint.kris.entity.ExampleText;
import com.saint.kris.repository.facade.TextRepository;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.UUID;

public interface ExampleTextRepository extends TextRepository<ExampleText, ExampleTextDao> {


    @Override
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    <S extends ExampleText> S save(S entity);

}
