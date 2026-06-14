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
    private Integer rowColNum;
    private Integer OrdinalColNum;
    private String sheetName;
    private Integer sheetIndex;
    private List<Integer> rows;
    private List<Integer> ordinals;
}
