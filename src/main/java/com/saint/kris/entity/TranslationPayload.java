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


@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@Entity
@Table(name = "translation_payload")
public class TranslationPayload extends Payload {

    @ManyToOne(cascade = {CascadeType.ALL},fetch = FetchType.LAZY)
    @JsonManagedReference
    private TranslationContent root;

    @OneToMany(mappedBy = "payload", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private Collection<TranslationTrait> traits = new ArrayList<>();



    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "translation_payload_content",
            joinColumns = @JoinColumn(name = "translation_payload_id"),
            inverseJoinColumns = @JoinColumn(name = "translation_content_id"))
    @Builder.Default
    @JsonBackReference
    private Collection<TranslationContent> contents = new ArrayList<>();

    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "translation_text_id", nullable = false)
    private TranslationText text;
}
