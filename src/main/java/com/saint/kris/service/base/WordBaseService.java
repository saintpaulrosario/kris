package com.saint.kris.service.base;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.service.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Getter
public class WordBaseService {
    private final WordService<Word, WordDao> wordService;
    private final TextService<Text, TextDao> textService;
    private final ContentService<Content, ContentDao> contentService;
    private final PayloadService<Payload, PayloadDao> payloadService;
    private final TraitService<Trait,TraitDao> traitService;
}
