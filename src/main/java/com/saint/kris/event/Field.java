package com.saint.kris.event;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Field <T> {
    private String name;
    private T currentValue;
    private T targetValue;
}