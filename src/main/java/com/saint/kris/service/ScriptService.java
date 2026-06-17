package com.saint.kris.service;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.ScriptRepository;
import com.saint.kris.repository.view.ScriptViewRepository;
import com.saint.kris.web.request.TextRequest;
import com.saint.kris.web.request.WordRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ScriptService {
    private final ScriptRepository scriptRepository;
    private final ScriptViewRepository scriptViewRepository;

    @Transactional
    public Script add(Word word) {
        // check if script already exists
        int ordinal = word.getOrdinal();

        Script script = scriptRepository.findByOrdinal(ordinal).orElse(Script.builder()
                .sku(UUID.randomUUID().toString())
                .ordinal(word.getOrdinal())
                .build());
                scriptRepository.save(script);

        return script;
    }

    public List<ScriptDao> retrieveAll() {
        return scriptViewRepository.findAllProjectedBy();
    }

    public Script getOrSave(TextRequest request) {
        return scriptRepository.findByOrdinal(request.getOrdinal())
                .orElseGet(() -> {
                    Script script = Script.builder()
                            .sku(UUID.randomUUID().toString())
                            .ordinal(request.getOrdinal())
                            .build();

                    return scriptRepository.save(script);
                });
    }

    public Optional<Script> retrieveEntityByOrdinal(Integer script) {
        var result = scriptRepository.findByOrdinal(script);
        return result;
    }
}
