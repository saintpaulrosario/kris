package com.saint.kris.web.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ScriptRequest {
    @NotBlank(message = "Sheet name is required")
    private String sheetName;
    @NotBlank(message = "reference Sheet name is required")
    private String refSheetName;

    private Integer sheetIndex;

    @NotBlank(message = "Language is required")
    private String language;

    @NotNull(message = "Version is required")
    private Integer version;

    @NotNull(message = "Reference column is required")
    private Integer referenceCol;
}
