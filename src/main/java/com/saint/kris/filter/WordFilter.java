package com.saint.kris.filter;

import lombok.Builder;
import lombok.Data;

import java.util.Collection;
import java.util.UUID;

@Data
@Builder
public class WordFilter {
    private Collection<UUID> scripts;
    private Collection<UUID> languages;
    private Collection<UUID> dialects;
}
