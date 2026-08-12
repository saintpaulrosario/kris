package com.saint.kris.web.response;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.Collection;

@Data
@NoArgsConstructor
public class TextResponse extends IdentifierResponse {
    private IdentifierResponse script;
    private IdentifierResponse word;
    private Collection<ContentResponse> contents;
}
