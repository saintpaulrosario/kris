package com.saint.kris.configuration;


import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.repository.base.WordBaseRepository;
import com.saint.kris.repository.facade.WordRepositoryFacade;
import com.saint.kris.service.*;
import com.saint.kris.service.base.BaseService;
import com.saint.kris.service.facade.*;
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
//
//    @Bean
//    public WordBaseService wordBaseService(
//            @Lazy WordServiceFacade<Word, WordDao> wordServiceFacade,
//            @Lazy TextServiceFacade<Text, TextDao> textServiceFacade,
//           @Lazy ContentServiceFacade<Content, ContentDao> contentServiceFacade,
//           @Lazy PayloadServiceFacade<Payload, PayloadDao> payloadServiceFacade,
//           @Lazy TraitServiceFacade<Trait,TraitDao> traitServiceFacade
//    ){
//        return new WordBaseService(wordServiceFacade, textServiceFacade, contentServiceFacade, payloadServiceFacade, traitServiceFacade);
//    }

    @Bean
    public BaseService services (@Lazy LanguageService languageService, @Lazy DialectService dialectService,
                                 @Lazy ScriptService scriptService,
                                 @Lazy TextService textService,
                                 @Lazy ImageService imageService,
                                 @Lazy AudioService audioService,
                                 @Lazy TranslationTextService translationTextService,
                                 @Lazy ContentService contentService,
                                 @Lazy PayloadService payloadService,
                                 @Lazy TranslationService translationService,
                                 @Lazy DefinitionService definitionService,
                                 @Lazy DefinitionTextService definitionTextService,
                                 @Lazy ExampleService exampleService,
                                 @Lazy TranslationContentService translationContentService,
                                 @Lazy TranslationPayloadService translationPayloadService,
                                 @Lazy MediumService mediumService,
                                 @Lazy WordService wordService,
                                 @Lazy TraitService traitService,
                                 @Lazy DefinitionContentService definitionContentService,
                                 @Lazy DefinitionPayloadService definitionPayloadService,
                                 @Lazy ExampleTextService exampleTextService,
                                 @Lazy TypeService typeService,
                                 @Lazy TranslationTraitService translationTraitService

    ) {
        return new BaseService(languageService,dialectService,scriptService,
                mediumService,
                textService,
                wordService,
                contentService,
                payloadService,
                traitService,
                translationService,
                translationTextService,
                definitionService,
                definitionTextService,
                translationContentService,
                definitionContentService,
                definitionPayloadService,
                exampleService,
                exampleTextService,
                typeService,
                translationTraitService
        );
    }


    @Bean
    public WordBaseRepository wordBaseRepository(@Lazy WordRepositoryFacade<Word, WordDao> wordRepositoryFacade){
        return new WordBaseRepository(wordRepositoryFacade);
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
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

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
