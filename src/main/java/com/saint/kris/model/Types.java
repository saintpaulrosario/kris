package com.saint.kris.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Types {
    TEXT("text"),
    IMAGE("image"),
    LANGUAGE("language"),
    TRANSLATION("translation"),
    TRANSLITERATION("transliteration"),
    VIDEO("video"),
    AUDIO("audio");

    private final String value;
}
