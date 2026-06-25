package com.saint.kris.service;

import com.saint.kris.entity.Script;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.ScriptRepository;
import com.saint.kris.repository.dao.ScriptDaoRepository;
import com.saint.kris.web.request.TextRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.Arrays;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ScriptService {
    private final ScriptRepository scriptRepository;
    private final ScriptDaoRepository scriptDaoRepository;

    public Optional<Script> findByOrdinal(Integer ordinal) {
        return scriptRepository.findByOrdinal(ordinal);
    }

    public Script getOrSave(Word word, TextRequest request) {
        var script = scriptRepository.findByOrdinal(request.getScript()).orElse(null);

        if(ObjectUtils.isEmpty(script)){
            script = Script.builder()
                    .sku(UUID.randomUUID())
                    .ordinal(request.getContent().getOrdinal())
                    .word(word)
                    .build();
        }

        return scriptRepository.save(script);
    }
}
