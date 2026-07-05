package com.saint.kris.service;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Getter
public class BaseService {
    private final ScriptService scriptService;
    private final DialectService dialectService;
    private final LanguageService languageService;
    private final ContentService contentService;
    private final TextService textService;
    private final WordService wordService;
    private final ImageService imageService;
    private final SoundService soundService;
    private final PayloadService payloadService;
    private final ElementService elementService;
}
