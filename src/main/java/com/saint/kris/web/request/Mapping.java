package com.saint.kris.web.request;

import com.saint.kris.model.NumberSystem;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Schema(description = "Script conversion mapping between two scripts")
public class Mapping {
    private boolean isKeyOrdinal;
    private boolean isValueOrdinal;
    private NumberSystem numberSystem;

    @Schema(
            description = "Source script identifier (script used as the key)",
            example = "1"
    )
    private Integer sourceScript;

    @Schema(
            description = "Target script identifier (script used as the value)",
            example = "2"
    )
    private Integer targetScript;

    @Schema(
            description = "Mapping of characters from source script to target script",
            example = "{\"A\":\"ߊ\", \"B\":\"ߓ\"}"
    )
    private Map<String, String> pairs;
}