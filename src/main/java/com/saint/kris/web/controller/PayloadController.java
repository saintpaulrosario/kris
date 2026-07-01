package com.saint.kris.web.controller;

import com.saint.kris.service.PayloadService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payload")
@RequiredArgsConstructor
public class PayloadController {
    private final PayloadService payloadService;
}
