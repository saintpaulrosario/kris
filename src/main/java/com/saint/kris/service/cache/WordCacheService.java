package com.saint.kris.service.cache;

import com.saint.kris.dao.TranslationDao;
import com.saint.kris.event.WordEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Collection;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WordCacheService {
    @Value("${app.cache.word}")
    private String CACHE_NAME;
    private final RedisTemplate<String, TranslationDao> redisTemplate;

    private String getKeyName(UUID sku){
        StringBuilder sb = new StringBuilder(CACHE_NAME).append(":").append(sku);
        String key = sb.toString();
        return CACHE_NAME + ":" + sku;
    }

    @EventListener
    @Async
    public void on(WordEvent wordEvent){
        switch (wordEvent.getType()){
            case WORD_FETCHED:
                add(wordEvent.getPayloads());
                break;
            default:
                break;
        }
    }

    private void add(TranslationDao translationDao){
        StringBuilder sb = new StringBuilder(CACHE_NAME).append(":").append(translationDao.getSku());
        String key = sb.toString();
        redisTemplate.opsForValue().set(key, translationDao, Duration.ofDays(1));
    }

    private void add(Collection<TranslationDao> translationDaoList){
        for(TranslationDao translationDao : translationDaoList){
            add(translationDao);
        }
    }

    public Collection<TranslationDao> retrieveAll() {
        return redisTemplate.opsForValue().multiGet(redisTemplate.keys(CACHE_NAME + ":*"));
    }
}
