package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Entity
@Table(name = "word_Text")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class WordText extends Text {

    @ManyToOne(cascade = CascadeType.ALL, optional = false,fetch = FetchType.LAZY)
    @JoinColumn(name = "word_id", nullable = false)
    private Word word;

    @OneToMany(mappedBy = "text", cascade = CascadeType.ALL,
            orphanRemoval = true,fetch = FetchType.LAZY)
    @Builder.Default
    private Collection<WordContent> contents = new ArrayList<>();
}
