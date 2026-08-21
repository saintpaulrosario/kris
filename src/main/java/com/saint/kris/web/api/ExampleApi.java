package com.saint.kris.web.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dto.*;
import com.saint.kris.entity.Example;

public abstract class ExampleApi extends WordApi<ExampleDto, ExampleTextDto, ExampleContentDto, ExamplePayloadDto, ExampleTraitDto>{
    public ExampleApi(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }
}
