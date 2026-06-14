package com.saint.kris.entity;

import com.saint.kris.model.Types;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "text")
@Getter
@Setter
@SuperBuilder
@RequiredArgsConstructor
public class Text extends BaseIdentity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(nullable = false)
    private Long id;

    @Enumerated(EnumType.STRING)
    private List<Types> types;

    @OneToMany(mappedBy = "text", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Content> contents = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "word_id")
    private Word word;


    // list image
    // list audio
    // translations
    // transliteration
    // ߟߊ
}

// gist