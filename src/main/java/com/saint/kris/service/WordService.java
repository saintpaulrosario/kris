package com.saint.kris.service;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.WordRepository;
import com.saint.kris.repository.view.WordViewRepository;
import com.saint.kris.web.request.WordRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class WordService {
    private final WordRepository wordRepository;
    private final WordViewRepository wordViewRepository;
    private final TextService textService;
    private final ContentService contentService;

    // create a new word

    @Transactional
    public Word save(WordRequest request){
        try {
            Word word =  wordRepository.findByOrdinal(request.getOrdinal())
                    .orElse(Word.builder()
                            .sku(UUID.randomUUID().toString())
                            .ordinal(request.getOrdinal())
                            .build());

            Text text  =  textService.getOrSave(word,request.getText());
            Content content = contentService.save(word,text,request.getText().getContent());

            return wordRepository.save(word);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public Optional<Word> findEntityByTextOrdinal(Integer ordinal) {
        return wordRepository.findByOrdinal(ordinal);
    }

    public Optional<WordDao> findByRow(Integer ordinal) {
        return null;
    }


    public List<WordDao> retrieveAll() {
        return wordViewRepository.findAllProjectedBy();
    }

    public Optional<WordDao> retrieveBySku(String sku) {
        return wordViewRepository.findProjectedBySku(sku);
    }

    public List<Word> findEntitiesByOrdinals(List<Integer> ordinals) {
        return wordRepository.findByOrdinalIn(ordinals);
    }

    public Optional<WordDao> retrieveByOrdinal(Integer ordinal) {
        var result = wordViewRepository.findProjectedByOrdinal(ordinal);
        return result;
    }

    public Optional<WordDao> findBySkuAndOrdinal(String sku, Integer ordinal) {
        var result =  wordViewRepository.findProjectedBySkuAndOrdinal(sku, ordinal);
        return result;
    }
}
