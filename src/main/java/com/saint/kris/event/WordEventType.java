package com.saint.kris.event;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum WordEventType implements EventType {
    WORD_ADDED("word_added"),
    WORD_UPDATED("word_update"),
    WORD_FETCHED("word_fetched"),
    WORD_DELETED("word_deleted");

    private final String value;
}
