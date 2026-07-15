package com.saint.kris.web.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ColumRequestSheet {
    private String name;
    private Integer index;
    private Integer version;
}
