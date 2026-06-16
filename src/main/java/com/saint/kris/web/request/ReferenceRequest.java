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
    private Integer ordinalColNum;
    private Integer refColNum;
    private Integer refLangNum;
    private Integer refScriptNum;
    private String sheetName;
    private Integer sheetIndex;
    // rows and ordinals with same index
    private List<Integer> rows;
    private List<Integer> ordinals;
}
