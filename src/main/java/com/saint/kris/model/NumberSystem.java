package com.saint.kris.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@RequiredArgsConstructor
@Getter
public enum NumberSystem {
    POSITIONAL("positional"),
    ADDITIVE("additive");

    @Getter
    private final String value;


    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static NumberSystem fromValue(String value) {
        return Arrays.stream(values())
                .filter(t -> t.value.equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow();
    }
}
