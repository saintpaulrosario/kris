package com.saint.kris.service;

import com.saint.kris.dao.TextDao;
import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TextRepository;
import com.saint.kris.repository.dao.TextDaoRepository;
import com.saint.kris.web.request.TextRequest;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.formula.functions.T;
import org.hibernate.NonUniqueResultException;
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
    private final ContentService contentService;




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

    public Optional<TextDao> retrieveBySku(UUID sku) {
        return textDaoRepository.findProjectedBySku(sku);
    }

    public Optional<TextDao> retrieveByOrdinal(Integer ordinal) {
        return textDaoRepository.findProjectedByOrdinal(ordinal);
    }

    public List<TextDao> retrieveAllByWordSku(UUID identifier) {
        return textDaoRepository.findAllProjectedByWordSku(identifier);
    }

    /***
     * save a script
     * @param row of the text
     * @param script persisted object
     * @param payload content of the text
     * @return a new instance or updated of Text object
     */
    public Text save(int row, Word script, String payload) {
        Text text = textRepository
                .findByOrdinalAndWord_Ordinal(script.getOrdinal(), script.getOrdinal())
                .orElseGet(() -> Text.builder()
                        .sku(UUID.randomUUID())
                        .ordinal(script.getOrdinal())
                        .word(script)
                        .build());
        text = textRepository.save(text);
        contentService.save(script,text,payload,row);
        return text;
    }

    /***
     * save or update a {@link Text}. To be used for {@link Language} persistence
     * this is to be used for saving a language
     * @param row associated with the text
     * @param script the {@link Script} associated with the text
     * @param language the {@link Language} associated with the text
     * @param ordinal of the text
     * @return  {@link Text}
     */
    public Text save(int row, Script script,Language language, Integer ordinal,String payload) {
        Text text = textRepository
                .findByOrdinalAndScript_ordinal(language.getOrdinal(), script.getOrdinal())
                .orElseGet(() -> { Text newText = Text.builder()
                        .sku(UUID.randomUUID())
                        .ordinal(ordinal)
                        .script(script)
                        .word(language)
                        .build();
                   return textRepository.save(newText);
                });

        contentService.save(script,language,text,row,payload);
        return text;
    }

    @Transactional
    public Text save(Script script, Language language, Dialect dialect, int ordinal, int rowNum, String payload) {
       // maybe create a new text?
        Text text = textRepository
                .findByOrdinalAndScript_ordinal(ordinal, script.getOrdinal())
                .orElseGet(() -> {
                    Text newText = Text.builder()
                            .sku(UUID.randomUUID())
                            .ordinal(ordinal)
                            .word(dialect)
                            .script(script)
                            .build();

                    return textRepository.save(newText);
                });

        contentService.save(script,language,dialect,text,rowNum,payload);
        return text;
    }

    public Optional<TextDao> retrieveByTextAndWordSku(UUID text, UUID word) {
        return textDaoRepository.findBySkuAndWord_Sku(text,word);
    }

    public List<TextDao> retrieveByWordSku(UUID skuUuid) {
        return textDaoRepository.findByWord_Sku(skuUuid);
    }

    public List<TextDao> retrieveByWordOrdinal(Integer ordinal) {
        return textDaoRepository.findByWord_ordinal(ordinal);
    }
}
