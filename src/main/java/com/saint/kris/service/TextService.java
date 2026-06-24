package com.saint.kris.service;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Type;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.TextRepository;
import com.saint.kris.repository.dao.TextDaoRepository;
import com.saint.kris.web.request.TextRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TextService {
   private final TextRepository textRepository;
   private final TextDaoRepository textDaoRepository;
   private final TypeService typeService;
   private final ScriptService scriptService;




    @Transactional
    public Text getOrSave(Word word,TextRequest request) {
        Script script = scriptService.findByOrdinal(request.getScript()).orElse(null);
        List<Type> types = typeService.findEntitiesByOrdinal(request.getTypes());

        Text text = textRepository.findByOrdinal(request.getOrdinal()).orElse(null);

        if(ObjectUtils.isEmpty(text)){
            text = Text.builder()
                    .sku(UUID.randomUUID())
                    .row(request.getRow())
                    .word(word)
                    .ordinal(request.getOrdinal())
                    .build();

            text = textRepository.save(text);
        }

        text.setTypes(types);
        text.getScripts().add(script);
        return textRepository.save(text);
    }

    public List<Text> findEntitiesByOrdinal(List<Integer> ordinals){
        return textRepository.findAllByOrdinalIn(ordinals);
    }

    public Optional<Text> findByOrdinal(Integer ordinal){
        return textRepository.findByOrdinal(ordinal);
    }

//    @Transactional
//    public Text update(Text text, Content content, int typeOrdinal) {
//        text.getContents().add(content);
//        return textRepository.save(text);
//    }

//    @Transactional
//    public Text update(Text text, Content content,Word word) {
//        text.getContents().add(content);
//        text.setWord(word);
//        return textRepository.save(text);
//    }

    public List<TextDao> retrieveAll() {
        var results = textDaoRepository.findAllProjectedBy();
        return results;
    }

    public Optional<TextDao> retrieveBySku(String sku) {
        return textDaoRepository.findProjectedBySku(sku);
    }

    public Optional<TextDao> retrieveByOrdinal(Integer ordinal) {
        return textDaoRepository.findProjectedByOrdinal(ordinal);
    }

    public List<TextDao> retrieveAllByWordSku(String identifier) {
        return textDaoRepository.findAllProjectedByWordSku(identifier);
    }
}
