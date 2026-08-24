package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;


@Table(name = "audio")
@Entity
@Getter
@SuperBuilder
@RequiredArgsConstructor
public class Audio extends Medium {
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "audio_dialect",
            joinColumns = @JoinColumn(name = "audio_id"),
            inverseJoinColumns = @JoinColumn(name = "dialect_id"))
    @Builder.Default
    @JsonManagedReference
    private Collection<Dialect> dialects = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "audio_language",
            joinColumns = @JoinColumn(name = "audio_id"),
            inverseJoinColumns = @JoinColumn(name = "language_id"))
    @Builder.Default
    @JsonManagedReference
    private Collection<Language> languages = new ArrayList<>();

    @ManyToMany(mappedBy = "audios", cascade = {CascadeType.PERSIST,
            CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JsonBackReference
    private Collection<ExampleTrait> examples = new ArrayList<>();

    @ManyToMany(mappedBy = "audios",fetch = FetchType.LAZY)
    @JsonBackReference
    private Collection<DefinitionTrait> definitions = new ArrayList<>();

    @ManyToMany(mappedBy = "audios", cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JsonBackReference
    private Collection<TranslationTrait> translations = new ArrayList<>();
}
