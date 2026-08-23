package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Table(name = "definition")
@Entity
@Getter
@SuperBuilder
@NoArgsConstructor
public class Definition extends Word {
//    @ManyToOne(cascade = CascadeType.ALL, optional = false,fetch = FetchType.LAZY)
//    @JoinColumn(name = "translation_id")
//    @JsonBackReference
//    private Translation translation;

    @ManyToMany(mappedBy = "definitions", cascade = {CascadeType.PERSIST,
            CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @Builder.Default
    private Collection<TranslationTrait> traits = new ArrayList<>();

    private Integer rank;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "Definition_type",
            joinColumns = @JoinColumn(name = "definition_id"),
            inverseJoinColumns = @JoinColumn(name = "type_id"))
    @Builder.Default
    private Collection<Type> types = new ArrayList<>();



    @ManyToMany(mappedBy = "definitions", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @Builder.Default
    private Collection<Translation> translations = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "definition_example",
            joinColumns = @JoinColumn(name = "definition_id"),
            inverseJoinColumns = @JoinColumn(name = "example_id"))
    @Builder.Default
    private Collection<Example> examples = new ArrayList<>();
}
