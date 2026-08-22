package com.saint.kris.web.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.dao.ImageDao;
import com.saint.kris.dto.ImageDto;

public abstract class ImageApi extends MediumApi<ImageDto>{
    public ImageApi(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }
}
