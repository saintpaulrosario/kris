package com.saint.kris.service.base;


import com.saint.kris.service.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;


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
   private final TranslationContentService translationContentService;
   private final TranslationPayloadService translationPayloadService;

   //private final TranslationP
}
