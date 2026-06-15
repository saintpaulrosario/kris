package com.saint.kris.service;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.TextRepository;
import com.saint.kris.repository.view.TextViewRepository;
import com.saint.kris.web.request.TextRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TextService {
   private final TextRepository textRepository;
   private final TextViewRepository textViewRepository;

    @Transactional
    public List<Text> save(List<TextRequest> texts) {
        try {
            List<Text> textList = new ArrayList<>();

            for (TextRequest textRequest : texts) {
              var text = Text.builder()
                      .sku(UUID.randomUUID().toString())
                      .row(textRequest.getRow())
                      .ordinal(textRequest.getOrdinal())
                      .build();

              textList.add(text);
            }
            return textRepository.saveAll(textList);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Text save(TextRequest request) {

        var text = Text.builder()
                .sku(UUID.randomUUID().toString())
                .row(request.getRow())
                .ordinal(request.getOrdinal())
                .types(request.getTypes())
                .build();

        return textRepository.save(text);
    }

    @Transactional
    public Text update(Text text, Content content) {
        text.getContents().add(content);
        return textRepository.save(text);
    }

    @Transactional
    public Text update(Text text, Content content,Word word) {
        text.getContents().add(content);
        text.setWord(word);
        return textRepository.save(text);
    }

    public List<TextDao> retrieveAll() {
        var results = textViewRepository.findAllProjectedBy();
        return results;
    }
}
