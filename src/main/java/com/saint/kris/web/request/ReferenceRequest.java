package com.saint.kris.web.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReferenceRequest {
    private boolean searchByRow;
    private boolean searchByOrdinal;

    private String sheetName;

    private Integer sheetIndex;

    private Integer refCol;
    // rows and ordinals with same index
    private List<Integer> rows;
    private List<Integer> ordinals;
}
