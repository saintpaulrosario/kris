package com.saint.kris.web.response;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Collection;

@Data
@NoArgsConstructor
public class WordResponse extends IdentifierResponse {
    private Collection<TextResponse> texts;
    private Collection<IdentifierResponse> images;
}
