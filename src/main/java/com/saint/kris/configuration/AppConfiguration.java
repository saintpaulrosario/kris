package com.saint.kris.configuration;


import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.repository.base.WordBaseRepository;
import com.saint.kris.repository.facade.WordRepository;
import com.saint.kris.service.*;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.base.WordBaseService;
import io.jsonwebtoken.io.Serializer;
import io.jsonwebtoken.jackson.io.JacksonSerializer;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.web.client.RestTemplate;

import java.util.Map;


@Configuration
public class AppConfiguration {


    @Bean
    public Serializer<Map<String, Object>> jacksonSerializer(){

        return new JacksonSerializer<>(objectMapper());
    }

    @Bean
    public WordBaseService wordBaseService(
            @Lazy WordService<Word, WordDao> wordService,
            @Lazy TextService<Text, TextDao> textService,
           @Lazy ContentService<Content, ContentDao> contentService,
           @Lazy PayloadService<Payload, PayloadDao> payloadService,
           @Lazy TraitService<Trait,TraitDao> traitService
    ){
        return new WordBaseService(wordService,textService,contentService,payloadService,traitService);
    }

    @Bean
    public BaseService services (@Lazy LanguageService languageService, @Lazy DialectService dialectService,
                                 @Lazy ScriptService scriptService,
                                 @Lazy TextService textService,
                                 @Lazy ImageService imageService,
                                 @Lazy SoundService soundService,
                                 @Lazy TranslationTextService translationTextService,
                                 @Lazy ContentService contentService,
                                 @Lazy PayloadService payloadService,
                                 @Lazy TranslationService translationService,
                                 @Lazy DefinitionService definitionService,
                                 @Lazy DefinitionTextService definitionTextService,
                                 @Lazy ExampleService exampleService,
                                 @Lazy TranslationContentService translationContentService,
                                 @Lazy TranslationPayloadService translationPayloadService
    ) {
        return new BaseService(languageService,dialectService,scriptService,textService,
                imageService,soundService,translationTextService, contentService,
                payloadService,translationService,definitionService,definitionTextService,exampleService,translationContentService,translationPayloadService);
    }

    @Bean
    public WordBaseRepository wordBaseRepository(@Lazy WordRepository<Word, WordDao> wordRepository){
        return new WordBaseRepository(wordRepository);
    }

    @Bean
    public RedisTemplate<String, TranslationDao> wordRedisTemplate(
            RedisConnectionFactory connectionFactory) {

        RedisTemplate<String, TranslationDao> template = new RedisTemplate<>();

        template.setConnectionFactory(connectionFactory);

        JacksonJsonRedisSerializer<TranslationDao> serializer =
                new JacksonJsonRedisSerializer<>(TranslationDao.class);

        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(serializer);

        template.afterPropertiesSet();

        return template;
    }

    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }


    @Bean
    public ObjectMapper objectMapper() {
        ObjectMapper mapper = new ObjectMapper();

        mapper.registerModule(new JavaTimeModule());

        mapper.configure(
                DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,
                false
        );
        return mapper;
    }


    @Bean
    public RestTemplate restTemplate(){
        return new RestTemplate();
    }
}
