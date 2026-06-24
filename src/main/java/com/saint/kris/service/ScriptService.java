package com.saint.kris.service;

import com.saint.kris.entity.Script;
import com.saint.kris.repository.ScriptRepository;
import com.saint.kris.repository.dao.ScriptDaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ScriptService {
    private final ScriptRepository scriptRepository;
    private final ScriptDaoRepository scriptDaoRepository;

    public Optional<Script> findByOrdinal(Integer ordinal) {
        return scriptRepository.findByOrdinal(ordinal);
    }
}
