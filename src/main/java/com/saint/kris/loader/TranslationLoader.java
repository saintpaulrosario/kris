package com.saint.kris.loader;

import com.saint.kris.web.api.WordApi;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.annotation.Order;


@ConditionalOnProperty(name = {"data.loader.word.root.init"}, havingValue = "true")
@Order(2)
@RequiredArgsConstructor
public class TranslationLoader implements ApplicationRunner{
    private final WordApi wordApi;

    @Override
    public void run(ApplicationArguments args) throws Exception {

    }
}
