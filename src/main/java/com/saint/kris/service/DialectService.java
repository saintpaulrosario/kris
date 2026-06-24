package com.saint.kris.service;

import com.saint.kris.entity.Dialect;
import com.saint.kris.repository.DialectRepository;
import com.saint.kris.repository.dao.DialectDaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DialectService {
    private final DialectRepository dialectRepository;
    private final DialectDaoRepository dialectDaoRepository;

    public Optional<Dialect> findByOrdinal(Integer ordinal) {
        return dialectRepository.findByOrdinal(ordinal);
    }
}
