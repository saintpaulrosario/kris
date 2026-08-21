package com.saint.kris.web.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dto.ScriptContentDto;
import com.saint.kris.dto.ScriptDto;
import com.saint.kris.dto.ScriptPayloadDto;
import com.saint.kris.dto.ScriptTextDto;

public abstract class ScriptApi extends WordApi<ScriptDto, ScriptTextDto, ScriptContentDto, ScriptPayloadDto,ScriptPayloadDto>{
    public ScriptApi(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }
}
