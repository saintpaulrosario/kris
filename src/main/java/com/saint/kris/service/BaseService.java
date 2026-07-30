package com.saint.kris.service;


import lombok.Getter;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Getter
public class BaseService {

  @Lazy private WordService wordService;
  @Lazy private LanguageService languageService;
  @Lazy private DialectService dialectService;
   @Lazy private ScriptService scriptService;
  @Lazy   private WordTextService wordTextService;
  @Lazy private WordPayloadService wordPayloadService;
}
