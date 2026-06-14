package com.saint.kris.loader;

import com.saint.kris.web.controller.WordController;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Slf4j
@Component
public class ScriptLoader extends BaseLoader implements CommandLineRunner {
    private final WordController wordController;


    @Override
    public void run(String... args) throws Exception {
        //var sheet = getByName()
    }
}
