package com.saint.kris.configuration;

import com.saint.kris.dao.WordDao;
import com.saint.kris.repository.SoundRepository;
import com.saint.kris.service.*;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

import java.util.UUID;

@Configuration
public class AppConfiguration {

    @Bean
    public RedisTemplate<String, WordDao> wordRedisTemplate(
            RedisConnectionFactory connectionFactory) {

        RedisTemplate<String, WordDao> template = new RedisTemplate<>();

        template.setConnectionFactory(connectionFactory);

        JacksonJsonRedisSerializer<WordDao> serializer =
                new JacksonJsonRedisSerializer<>(WordDao.class);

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
    public ObjectMapper objectMapper(){
        ObjectMapper mapper = JsonMapper.builder()
                //.configure(SerializationFeature., false)
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                .configure(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES, false)
                .build();
        return mapper;
    }

    @Bean
    public BaseService getServices(@Lazy ScriptService scriptService, @Lazy DialectService dialectService,
                                   @Lazy LanguageService languageService, @Lazy ContentService contentService,
                                   @Lazy TextService textService, @Lazy WordService wordService,
                                  @Lazy ImageService imageService,@Lazy SoundService soundService,
                                  @Lazy PayloadService payloadService, @Lazy ElementService elementService,
                                 @Lazy ExamplePayloadService examplePayloadService,
                                 @Lazy  ExampleContentService exampleContentService,
                                   @Lazy ExampleTextService exampleTextService
    ) {

        BaseService service = new BaseService(scriptService, dialectService,
                languageService, contentService, textService, wordService,
                imageService, soundService, payloadService, elementService,examplePayloadService,exampleContentService,exampleTextService);

        return service;
    }

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**").allowedOrigins("*");
            }
        };
    }
}
