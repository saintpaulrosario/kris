package com.saint.kris.service;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.*;
import com.saint.kris.repository.WordRepository;
import com.saint.kris.repository.dao.WordDaoRepository;
import com.saint.kris.web.request.WordRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class WordService {
    private final WordRepository wordRepository;
    private final WordDaoRepository wordDaoRepository;
    private final TextService textService;
    private final ContentService contentService;
    private final SoundService soundService;
    private final ScriptService scriptService;
    private final LanguageService languageService;
    private final DialectService dialectService;

    // create a new word

    @Transactional
    public Word save(WordRequest request){
        try {
            Word word =  wordRepository.findByOrdinal(request.getOrdinal()).orElse(null);
            if(ObjectUtils.isEmpty(word)){
                word = Word.builder()
                        .sku(UUID.randomUUID())
                        .ordinal(request.getOrdinal())
                        .build();

                word = wordRepository.save(word);
            }

            // language
            // dialect

            //List<Image> images = imageService.save(word,request.getImages());

            //Script script = scriptService.getOrSave(word,request.getText());
            //Text text  =  textService.getOrSave(word,request.getText(),script);

            //Language language = languageService.getOrSave()
            //Content content = contentService.save(word,text,request.getText().getContent());


            //List<Sound> sounds = soundService.save(payload,request.getText().getContent());
            return word;
            //return wordRepository.save(word);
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
        return wordDaoRepository.findAllProjectedBy();
    }

    public Optional<WordDao> retrieveBySku(UUID sku) {
        return wordDaoRepository.findProjectedBySku(sku);
    }

    public List<Word> findEntitiesByOrdinals(List<Integer> ordinals) {
        return wordRepository.findByOrdinalIn(ordinals);
    }

    public Optional<WordDao> retrieveByOrdinal(Integer ordinal) {
        var result = wordDaoRepository.findProjectedByOrdinal(ordinal);
        return result;
    }

    public Optional<WordDao> findBySkuAndOrdinal(UUID sku, Integer ordinal) {
        var result =  wordDaoRepository.findProjectedBySkuAndOrdinal(sku, ordinal);
        return result;
    }

    public Word add(int rowNum, int ordinal, int script, int language, int dialect, int type, int root, int rank, String payload) {
        log.info("Adding word with rowNum={}, ordinal={}, script={}, language={}, dialect={}, type={}, root={}, rank={}, text={}",
                rowNum, ordinal, script, language, dialect, type, root, rank, payload);
        Script wordScript = scriptService.findEntityByOrdinal(script).orElseThrow();
        Language wordLanguage = languageService.findEntityByOrdinal(language).orElseThrow();
        Dialect wordDialect = dialectService.findEntityByOrdinal(dialect).orElseThrow();

        Word word = wordRepository.findByOrdinal(ordinal).orElseGet(() -> {
            Word w = Word.builder()
                    .sku(UUID.randomUUID())
                    .ordinal(ordinal)
                    .build();
            return wordRepository.save(w);
        });
        Text text = textService.add(wordScript,wordLanguage,wordDialect,word,rowNum,rank,payload);
        return word;
    }

    public Optional<Word> findByOrdinal(Integer ordinal) {
        return wordRepository.findByOrdinal(ordinal);
    }
}
