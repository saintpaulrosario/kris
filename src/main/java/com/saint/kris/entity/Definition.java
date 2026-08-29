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

@Table(name = "definition")
@Entity
@Getter
@SuperBuilder
@NoArgsConstructor
@Setter
public class Definition extends Word {

    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JoinColumn(name = "type_id")
    @JsonBackReference
    private Type type;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "translation_id")
    @JsonBackReference
    private Translation translation;

    @OneToOne(cascade = CascadeType.ALL, optional = false, orphanRemoval = true)
    @JoinColumn(name = "example_id", nullable = false, unique = true)
    private Example example;

}
