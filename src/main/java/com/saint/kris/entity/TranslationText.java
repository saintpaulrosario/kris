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
public class TranslationText extends Text {

    @ManyToOne(cascade = CascadeType.ALL, optional = false,fetch = FetchType.LAZY)
    @JoinColumn(name = "word_id", nullable = false)
    private Translation translation;

    @OneToMany(mappedBy = "text", cascade = CascadeType.ALL,
            orphanRemoval = true,fetch = FetchType.LAZY)
    @Builder.Default
    private Collection<TranslationContent> contents = new ArrayList<>();
}
