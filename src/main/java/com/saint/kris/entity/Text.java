package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.saint.kris.model.Types;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "text")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor

public class Text extends BaseIdentity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(nullable = false)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private List<Types> types = new ArrayList<>();

    @OneToMany(mappedBy = "text", cascade = CascadeType.ALL)
    @Builder.Default
    @JsonManagedReference
    private List<Content> contents = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "word_id")
    @JsonBackReference
    private Word word;

//    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
//    @JoinColumn(name = "language_id")
//    private Text language;
//
//    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
//    @JoinColumn(name = "script_id")
//    private Text script;

// list image
    // list audio
    // translations
    // transliteration
    // ߟߊ
}

// gist