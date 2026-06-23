package com.saint.kris.service;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.TextRepository;
import com.saint.kris.repository.view.TextViewRepository;
import com.saint.kris.web.request.TextRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TextService {
   private final TextRepository textRepository;
   private final TextViewRepository textViewRepository;



    @Transactional
    public Text getOrSave(Word word,TextRequest request) {
        Text script = textRepository.findByOrdinal(request.getScript()).orElse(null);
        Text language = textRepository.findByOrdinal(request.getLanguage()).orElse(null);
        Text dialect = textRepository.findByOrdinal(request.getDialect()).orElse(null);
        Text text = textRepository.findByOrdinalEquals(request.getOrdinal()).orElse(Text.builder()
                .sku(UUID.randomUUID().toString())
                .row(request.getRow())
                .word(word)
                .ordinal(request.getOrdinal())
                .build());

        List<Text> types = findEntitiesByOrdinal(request.getTypes());
        text.setTypes(types);
        text.getScripts().add(script);
        text.getDialects().add(dialect);
        text.getLanguages().add(language);
        // todo same for dialects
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
        var results = textViewRepository.findAllProjectedBy();
        return results;
    }

    public Optional<TextDao> retrieveBySku(String sku) {
        return textViewRepository.findProjectedBySku(sku);
    }

    public Optional<TextDao> retrieveByOrdinal(Integer ordinal) {
        return textViewRepository.findProjectedByOrdinal(ordinal);
    }

    public List<TextDao> retrieveAllByWordSku(String identifier) {
        return textViewRepository.findAllProjectedByWordSku(identifier);
    }
}
