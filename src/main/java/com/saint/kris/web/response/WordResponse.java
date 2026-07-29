package com.saint.kris.web.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Collection;

@Getter
@Setter
@NoArgsConstructor
public class WordResponse extends IdentifierResponse {
    private Collection<IdentifierResponse> texts;
    private Collection<IdentifierResponse> images;
}
