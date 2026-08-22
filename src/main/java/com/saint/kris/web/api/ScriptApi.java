package com.saint.kris.web.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dto.*;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "script", description = "script operations")
public abstract class ScriptApi extends WordApi<ScriptDto, ScriptTextDto, ScriptContentDto, ScriptPayloadDto, ScriptTraitDto>{
    public ScriptApi(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }
}
