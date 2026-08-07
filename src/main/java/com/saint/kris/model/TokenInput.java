package com.saint.kris.model;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class TokenInput {
    private String subject;
    private String issuer;
    private Map<String,Object> claims;
    private String type;
}
