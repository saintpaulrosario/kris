package com.saint.kris.entity;

import com.saint.kris.model.Types;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
@Entity
@Table(name = "text")
public class Text extends BaseIdentifier {
    private String sku;
    private Content content;
    private List<Types> types;
}

// gist