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


@Table(name = "translation_content")
@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class TranslationContent extends Content {
    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JoinColumn(name = "text_id",nullable = false)
    @JsonBackReference
    private TranslationText text;

    @ManyToMany(mappedBy = "contents", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    @JsonManagedReference
    private Collection<TranslationPayload> payloads = new ArrayList<>();
}
