package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Entity
@Table(name = "translation_Text")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class TranslationText extends Text {

    @ManyToOne(cascade = CascadeType.ALL, optional = false,fetch = FetchType.LAZY)
    @JoinColumn(name = "translation_id", nullable = false)
    @JsonBackReference
    private Translation translation;

    @OneToMany(mappedBy = "text", cascade = CascadeType.ALL,
            orphanRemoval = true,fetch = FetchType.LAZY)
    @Builder.Default
    @JsonManagedReference
    private Collection<TranslationContent> contents = new ArrayList<>();
}
