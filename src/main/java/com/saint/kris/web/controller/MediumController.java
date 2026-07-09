package com.saint.kris.web.controller;

import com.saint.kris.service.MediumService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("medium")
@RequiredArgsConstructor
public class MediumController {
    private final MediumService mediumService;
}
