package com.saint.kris.web.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dto.*;
import com.saint.kris.entity.Dialect;

public abstract class DialectApi extends WordApi<DialectDto, DialectTextDto, DialectContentDto, DialectPayloadDto, DialectTraitDto>{
    public DialectApi(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }
}
