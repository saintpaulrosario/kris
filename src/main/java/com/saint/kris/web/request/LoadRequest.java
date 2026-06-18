package com.saint.kris.web.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.saint.kris.model.Types;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class LoadRequest  {
    @NotNull(message = "type cannot be blank")
    private Types type;

    // for processing excel file purpose
    @NotBlank(message = "language cannot be blank")
    private String language;

    @NotNull(message = "version cannot be blank")
    private Integer version;

    @NotNull(message = "rowColNum cannot be blank")
    private Integer rowCol;
    private Integer ordinalCol;
    private Integer payloadCol;
    private Integer typeCol;
    private Integer langCol;
    private Integer scriptCol;
    private Integer dialectCol;
    private Integer limitRow;

    @NotBlank(message = "sheetName cannot be blank")
    private String sheetName;
    private Integer sheetIndex;

    @NotNull(message = "reference cannot be blank")
    private ReferenceRequest reference;
}
