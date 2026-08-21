package com.saint.kris.web.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dto.*;

public abstract class LanguageApi extends WordApi<LanguageDto, LanguageTextDto, LanguageContentDto, LanguagePayloadDto, LanguageTraitDto>{
    public LanguageApi(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }
}
