package com.saint.kris.dto;

import com.saint.kris.entity.Identifier;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttributeDto {
    private UUID text;
    private UUID script;
    private UUID dialect;
    private UUID language;
    private UUID trait;
    private Collection<UUID> sounds;
}
