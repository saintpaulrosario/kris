package com.saint.kris.service;

import com.saint.kris.dao.ScriptDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.model.Types;
import com.saint.kris.repository.ScriptRepository;
import com.saint.kris.repository.dao.ScriptDaoRepository;
import com.saint.kris.web.request.TextRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ScriptService {
    private final ScriptRepository scriptRepository;
    private final ScriptDaoRepository scriptDaoRepository;
    private final TextService textService;

    public Optional<Script> findByOrdinal(Integer ordinal) {
        return scriptRepository.findByOrdinal(ordinal);
    }


    /***
     * add or update a script
     * @param row line number of the payload
     * @param ordinal ordinal identifier of the payload
     * @param payload the text value of the script
     * @return the script
     */
    public Script add(int row, int ordinal, String payload) {
        Script script =  scriptRepository.findByOrdinal(ordinal)
                .orElseGet(() ->
                        Script.builder()
                                .sku(UUID.randomUUID())
                                .ordinal(ordinal)
                                //.discriminant(Types.SCRIPT)
                                .build()

                );

         script = scriptRepository.save(script);
        Text text = textService.save(row,script, payload);
        return script;
    }

    public List<ScriptDao> fetchAll() {
        return scriptDaoRepository.findAllProjectedBy();
    }
}
