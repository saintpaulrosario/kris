package com.saint.kris.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Collection;
import java.util.Set;
import java.util.UUID;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class IdentifierDto extends AuditDto {

    //@JsonProperty(index = 0)
    private UUID sku;


    //@JsonProperty(index = 1)
    private Collection<Integer> rows;

   // @JsonProperty(index = 2)
    private Integer ordinal;

    //@JsonProperty(index = 4)
    private Set<String> urls;
}
