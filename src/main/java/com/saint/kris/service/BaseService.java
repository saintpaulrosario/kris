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
   final   private TextService translationTextService;
   private final ImageService imageService;
   private final SoundService soundService;
}
