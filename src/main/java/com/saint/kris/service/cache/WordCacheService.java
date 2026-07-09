package com.saint.kris.service.cache;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Word;
import com.saint.kris.event.WordEvent;
import jakarta.persistence.Cacheable;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.CacheManager;
import org.springframework.context.event.EventListener;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WordCacheService {
    @Value("${app.cache.word}")
    private String CACHE_NAME;
    private final RedisTemplate<String, WordDao> redisTemplate;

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

    private void add(WordDao wordDao){
        StringBuilder sb = new StringBuilder(CACHE_NAME).append(":").append(wordDao.getSku());
        String key = sb.toString();
        redisTemplate.opsForValue().set(key,wordDao, Duration.ofDays(1));
    }

    private void add(Collection<WordDao> wordDaoList){
        for(WordDao wordDao : wordDaoList){
            add(wordDao);
        }
    }

    public Collection<WordDao> retrieveAll() {
        return redisTemplate.opsForValue().multiGet(redisTemplate.keys(CACHE_NAME + ":*"));
    }
}
