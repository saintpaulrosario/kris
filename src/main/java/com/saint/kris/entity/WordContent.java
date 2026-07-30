package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;


@Table(name = "word_content")
@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class WordContent extends Content {
    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JoinColumn(name = "text_id",nullable = false)
    private WordText text;

    @OneToMany(mappedBy = "content", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    private Collection<WordPayload> wordPayloads = new ArrayList<>();
}
