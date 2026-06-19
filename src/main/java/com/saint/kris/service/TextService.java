package com.saint.kris.service;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.model.Types;
import com.saint.kris.repository.TextRepository;
import com.saint.kris.repository.view.TextViewRepository;
import com.saint.kris.web.request.TextRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TextService {
   private final TextRepository textRepository;
   private final TextViewRepository textViewRepository;



    @Transactional
    public Text getOrSave(Word word,TextRequest request) {
        Text text = textRepository.findByOrdinalEquals(request.getOrdinal()).orElse(Text.builder()
                .sku(UUID.randomUUID().toString())
                .row(request.getRow())
                .ordinal(request.getOrdinal())
                .build());

        List<Text> types = findEntitiesByOrdinal(request.getTypes());

        text.setWord(word);
        text.setTypes(types);
        // todo same for dialects

        return textRepository.save(text);
    }

    public List<Text> findEntitiesByOrdinal(List<Integer> ordinals){
        return textRepository.findAllByOrdinalIn(ordinals);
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

}
