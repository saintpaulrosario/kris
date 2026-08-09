package com.saint.kris.service;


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
   final   private TranslationTextService translationTextService;
   private final ImageService imageService;
   private final SoundService soundService;

}
