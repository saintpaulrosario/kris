package com.saint.kris.web.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.saint.kris.model.Types;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.modelmapper.internal.bytebuddy.build.ToStringPlugin;


import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class LoadRequest {
    @NotNull(message = "type cannot be blank")
    private Types type;

    @NotBlank(message = "sheetName cannot be blank")
    private String sheetName;

    // for processing excel file purpose
    @NotBlank(message = "language cannot be blank")
    private String language;

//    @NotBlank(message = "script cannot be blank")
//    private Integer scriptOrdinal;

    @NotNull(message = "version cannot be blank")
    private Integer version;

    @NotNull(message = "rowColNum cannot be blank")
    private Integer rowColNum;

    @NotNull(message = "OrdinalColNum cannot be blank")
    private Integer OrdinalColNum;

    @NotNull(message = "bodyColumn cannot be blank")
    private Integer bodyColumn;

    @NotNull(message = "reference cannot be blank")
    private ReferenceRequest reference;
}
