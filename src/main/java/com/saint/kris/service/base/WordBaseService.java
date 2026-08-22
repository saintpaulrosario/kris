package com.saint.kris.service.base;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.service.facade.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class WordBaseService {
    private final WordServiceFacade<Word, WordDao> wordServiceFacade;
    private final TextServiceFacade<Text, TextDao> textServiceFacade;
    private final ContentServiceFacade<Content, ContentDao> contentServiceFacade;
    private final PayloadServiceFacade<Payload, PayloadDao> payloadServiceFacade;
    private final TraitServiceFacade<Trait,TraitDao> traitServiceFacade;
}
