package com.saint.kris.dto;

import com.saint.kris.entity.Text;
import lombok.Data;

import java.util.List;

@Data
public class WordDto extends BaseIdentityDto {
    private List<TextDto> texts;

}
