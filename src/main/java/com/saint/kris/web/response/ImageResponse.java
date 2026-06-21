package com.saint.kris.web.response;

import com.saint.kris.dto.BaseIdentityDto;
import com.saint.kris.dto.WordDto;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@Data
public class ImageResponse extends BaseIdentityDto {
    private String payload;
    private String contentType;

    private String fileName;

    private String description;

    private List<String> tags;

    private long size;

    private List<BaseIdentityDto> words;
    private List<BaseIdentityDto> sounds;
}
