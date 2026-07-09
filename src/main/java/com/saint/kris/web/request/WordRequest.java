package com.saint.kris.web.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class WordRequest {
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

    @NotNull(message = "row column is required")
    private Integer row;

    @NotNull(message = "ordinal column is required")
    private Integer ordinal;

    @NotNull(message = "script column is required")
    private Integer script;

    @NotNull(message = "lang column is required")
    private Integer lang;

    @NotNull(message = "dialect column is required")
    private Integer dialect;

    @NotNull(message = "type column is required")
    private Integer type;

    @NotNull(message = "subType column is required")
    private Integer subType;

    @NotNull(message = "root column is required")
    private Integer root;

    @NotNull(message = "payload column is required")
    private Integer payload;

    @NotNull(message = "rank column is required")
    private Integer rank;

    @NotNull(message = "sound column is required")
    private Integer sound;

    @NotNull(message = "image column is required")
    private Integer image;

    private Integer limit;

}
