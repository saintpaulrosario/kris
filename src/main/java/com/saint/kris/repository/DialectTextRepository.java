package com.saint.kris.repository;

import com.saint.kris.dao.DialectDao;
import com.saint.kris.dao.DialectTextDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.DialectText;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.facade.TextRepository;
import com.saint.kris.repository.facade.WordRepository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DialectTextRepository extends TextRepository<DialectText, DialectTextDao> {
}
