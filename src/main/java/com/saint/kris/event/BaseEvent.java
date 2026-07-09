package com.saint.kris.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@NoArgsConstructor
@SuperBuilder
@AllArgsConstructor
public class BaseEvent<T,U> {
    private EventType type;
    private Integer ordinal;
    private T payload;
    private Set<Field<U>> fields;
    private LocalDateTime timestamp;
}