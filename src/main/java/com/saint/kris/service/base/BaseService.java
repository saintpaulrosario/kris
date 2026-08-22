package com.saint.kris.service.base;


import com.saint.kris.service.*;
import com.saint.kris.service.facade.ContentServiceFacade;
import com.saint.kris.service.facade.PayloadServiceFacade;
import com.saint.kris.service.facade.TextServiceFacade;
import lombok.Getter;
import lombok.RequiredArgsConstructor;


@Getter
@RequiredArgsConstructor
public class BaseService {
   final private LanguageService languageService;
   final private DialectService dialectService;
    final private ScriptService scriptService;
   final  private TextServiceFacade textServiceFacade;
   private final ImageService imageService;
   private final AudioService audioService;
   private final TranslationTextService translationTextService;
   private final ContentServiceFacade contentServiceFacade;
   private final PayloadServiceFacade payloadServiceFacade;
   private final TranslationService translationService;
   private final DefinitionService definitionService;
   private final DefinitionTextService definitionTextService;
   private final ExampleService exampleService;
   private final TranslationContentService translationContentService;
   private final TranslationPayloadService translationPayloadService;

   //private final TranslationP
}
