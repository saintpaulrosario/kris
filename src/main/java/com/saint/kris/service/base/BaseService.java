package com.saint.kris.service.base;


import com.saint.kris.entity.DefinitionPayload;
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
   private final MediumService mediumService;
   private final TextService textService;
   private final WordService wordService;
   private final ContentService contentService;
   private final PayloadService payloadService;
   private final TraitService traitService;
   private final TranslationService translationService;
   private final TranslationTextService translationTextService;
   private final DefinitionService definitionService;
   private final DefinitionTextService definitionTextService;
   private final TranslationContentService translationContentService;
   private final DefinitionContentService definitionContentService;
   private final DefinitionPayloadService definitionPayloadService;
   private final ExampleService exampleService;
   private final ExampleTextService exampleTextService;
   private final TypeService typeService;
   private final TranslationTraitService translationTraitService;
}
