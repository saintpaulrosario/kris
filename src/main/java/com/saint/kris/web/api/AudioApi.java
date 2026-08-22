package com.saint.kris.web.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.AudioDao;
import com.saint.kris.dto.AudioDto;

public abstract class AudioApi extends MediumApi<AudioDto>{
    public AudioApi(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }
}
