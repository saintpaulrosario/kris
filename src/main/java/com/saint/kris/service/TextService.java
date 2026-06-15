package com.saint.kris.service;

import com.saint.kris.entity.Content;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.TextRepository;
import com.saint.kris.repository.WordRepository;
import com.saint.kris.web.request.TextRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TextService {
   private  final TextRepository textRepository;

    public List<Text> save(List<TextRequest> texts) {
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
    }

    public Text save(TextRequest request) {

        var text = Text.builder()
                .sku(UUID.randomUUID().toString())
                .row(request.getRow())
                .ordinal(request.getOrdinal())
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
}
