package com.saint.kris.web.response;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.Collection;

@Data
@NoArgsConstructor
public class ContentResponse extends IdentifierResponse{
    private Collection<IdentifierResponse> languages;
    private Collection<PayloadResponse> payloads;
}
