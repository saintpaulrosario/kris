package com.saint.kris.service;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.ScriptRepository;
import com.saint.kris.repository.dao.ScriptDaoRepository;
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
    private final ScriptDaoRepository scriptDaoRepository;
    private final TextService textService;

    public Optional<ScriptDao> findByOrdinal(Integer ordinal) {
        return scriptDaoRepository.findAllProjectedByOrdinal(ordinal);
    }


    /***
     * add or update a script
     * @param row line number of the payload
     * @param ordinal ordinal identifier of the payload
     * @param payload the text value of the script
     * @return {@link Script}
     */
    @Transactional
    public Script add(Integer row, Integer ordinal, String payload, Integer rank) {
        Script script =  scriptRepository.findByOrdinal(ordinal)
                .orElse(Script.builder()
                                .sku(UUID.randomUUID())
                                .ordinal(ordinal)
                                .build());

         script = scriptRepository.save(script);
        textService.add(script,script,null,null,null, row, payload,rank);
        return script;
    }

    public List<ScriptDao> fetchAll() {
        return scriptDaoRepository.findAllProjectedBy();
    }

    public Optional<ScriptDao> findBySku(UUID identifierUuid) {
        return scriptDaoRepository.findBySku(identifierUuid);
    }

    public Optional<Script> findEntityByOrdinal(Integer scriptOrdinal) {
        return scriptRepository.findByOrdinal(scriptOrdinal);
    }
}
