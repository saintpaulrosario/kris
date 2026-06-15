package com.saint.kris.utility;

import com.saint.kris.model.Types;
import lombok.experimental.UtilityClass;

import java.util.UUID;

@UtilityClass
public class SkuGenerator {

    private String get(Types type){
        return type.getValue() + UUID.randomUUID().toString();
    }
}
