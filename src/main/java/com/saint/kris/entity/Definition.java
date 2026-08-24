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

    @ManyToMany(mappedBy = "definitions", cascade = {CascadeType.PERSIST,
            CascadeType.MERGE, CascadeType.REFRESH,
            CascadeType.DETACH},fetch = FetchType.LAZY)
    @Builder.Default
    private Collection<TranslationTrait> translations = new ArrayList<>();

    private Integer rank;

    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JoinColumn(name = "type_id")
    private Type type;

}
