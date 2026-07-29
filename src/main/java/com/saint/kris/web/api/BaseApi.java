package com.saint.kris.web.api;

import com.saint.kris.entity.Word;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.IdentifierResponse;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;

import java.util.Collection;
import java.util.Objects;


@RequiredArgsConstructor
public class BaseApi {
    private final ModelMapper modelMapper;

    public ApiResult<Object> getApiResult(Object dto) {
        Object payload =  modelMapper.map(
                dto,
                new TypeToken<Object>() {}.getType()
        );

        return ApiResult.<Object>builder()
                .success(true)
                .payload(payload)
                .build();
    }
}
