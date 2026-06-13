package com.saint.kris.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "word")
@Data
public class Word extends BaseIdentifier {
    @Id
    private Long id;
    private String sku;
    private List<Text> texts;
}

// word
// texts