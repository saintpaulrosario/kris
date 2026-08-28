package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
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

    private Integer rank;

    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JoinColumn(name = "type_id")
    @JsonManagedReference
    private Type type;

    @ManyToMany(mappedBy = "definitions")
    @JsonManagedReference
    private Collection<Translation> translations = new ArrayList<>();
}
