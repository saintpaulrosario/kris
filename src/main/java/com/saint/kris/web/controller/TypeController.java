package com.saint.kris.web.controller;

import com.saint.kris.entity.Type;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("type")
public class TypeController {
    public ResponseEntity<List<Type>> retrieveAll(){
        return null;
    }
}
