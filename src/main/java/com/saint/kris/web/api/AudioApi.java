package com.saint.kris.web.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.AudioDao;
import com.saint.kris.dto.AudioDto;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "audio", description = "audio operations")
public abstract class AudioApi extends MediumApi<AudioDto>{
    public AudioApi(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }
}
