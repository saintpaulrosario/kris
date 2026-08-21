package com.saint.kris.service;

import com.saint.kris.dao.ScriptTextDao;
import com.saint.kris.entity.ScriptText;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.facade.TextRepository;
import org.springframework.stereotype.Service;

@Service
public class ScriptTextService extends TextService<ScriptText, ScriptTextDao> {
    public ScriptTextService(TextRepository<ScriptText, ScriptTextDao> repository) {
        super(repository);
    }

    @Override
    public ScriptText add(Word word, Integer script, String payload) {
        return null;
    }
}
