package com.saint.kris.service;

import com.saint.kris.entity.Content;
import com.saint.kris.entity.Text;
import com.saint.kris.repository.TextRepository;
import com.saint.kris.repository.WordRepository;
import com.saint.kris.web.request.TextRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TextService {
   private  final TextRepository textRepository;

    public List<Text> save(List<TextRequest> texts) {
        List<Text> textList = new ArrayList<>();

        for (TextRequest textRequest : texts) {
          var text = Text.builder().build();
          textList.add(text);
        }

       return textRepository.saveAll(textList);
    }

    public Text save(TextRequest textRequest) {
        var text = Text.builder().build();
        return textRepository.save(text);
    }

    public Text update(Text text, Content content) {
        text.getContents().add(content);
        return textRepository.save(text);
    }
}
