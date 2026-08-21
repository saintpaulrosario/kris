package com.saint.kris.configuration;


import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.saint.kris.dao.TranslationDao;
import com.saint.kris.service.*;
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
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.Map;


@Configuration
public class AppConfiguration {


    @Bean
    public Serializer<Map<String, Object>> jacksonSerializer(){

        return new JacksonSerializer<>(objectMapper());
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
                                 @Lazy ExampleService exampleService
    ) {
        return new BaseService(languageService,dialectService,scriptService,textService,
                imageService,soundService,translationTextService, contentService,
                payloadService,translationService,definitionService,definitionTextService,exampleService);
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
