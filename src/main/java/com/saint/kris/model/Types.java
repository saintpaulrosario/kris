package com.saint.kris.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import jakarta.persistence.EnumeratedValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum Types {
    SCRIPT("script"),
    TYPE("type"),
    IMAGE("image"),
    WORD("word"),
    LANGUAGE("language"),
    EXAMPLE("language"),
    DIALECT("dialect"),
    TRANSLATION("translation"),
    TRANSLITERATION("transliteration"),
    VIDEO("video"),
    AUDIO("audio");

    @EnumeratedValue
    private final String value;


    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static Types fromValue(String value) {
        return Arrays.stream(values())
                .filter(t -> t.value.equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow();
    }

}
