package com.saint.kris.web.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dto.*;

public abstract class ScriptApi extends WordApi<ScriptDto, ScriptTextDto, ScriptContentDto, ScriptPayloadDto, ScriptTraitDto>{
    public ScriptApi(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }
}
