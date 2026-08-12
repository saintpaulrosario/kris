package com.saint.kris.web.response;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.Collection;

@Data
@NoArgsConstructor
public class PayloadResponse extends IdentifierResponse{
    private String value;
    private Collection<IdentifierResponse> dialects;
    private Collection<IdentifierResponse> sounds;
}
