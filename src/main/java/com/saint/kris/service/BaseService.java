package com.saint.kris.service;


import com.saint.kris.entity.TranslationContent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;


@Getter
@RequiredArgsConstructor
public class BaseService {
   final private LanguageService languageService;
   final private DialectService dialectService;
    final private ScriptService scriptService;
   final  private TextService textService;
   private final ImageService imageService;
   private final SoundService soundService;
   private final TranslationTextService translationTextService;
   private final  ContentService contentService;
   private final PayloadService payloadService;
   private final TranslationService translationService;
   private final DefinitionService definitionService;
   private final DefinitionTextService definitionTextService;
   private final ExampleService exampleService;

   //private final TranslationP
}
