package com.saint.kris.service;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Text;
import com.saint.kris.repository.ScriptRepository;
import com.saint.kris.repository.view.ScriptViewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ScriptService {
    private final ScriptRepository scriptRepository;
    private final ScriptViewRepository scriptViewRepository;

    @Transactional
    public Script add(List<Text> texts, int ordinal) {
        // check if script already exists

        Script script = Script.builder().texts(texts)
                .sku(UUID.randomUUID().toString())
                .ordinal(ordinal)
                .texts(texts)
                .build();
        return scriptRepository.save(script);
    }

    public List<ScriptDao> retrieveAll() {
        return scriptViewRepository.findAllProjectedBy();
    }
}
