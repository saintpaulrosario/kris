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
public class Definition extends Word {

    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JoinColumn(name = "type_id")
    @JsonBackReference
    @Setter
    private Type type;


    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "translation_id",unique = true)
    @JsonBackReference
    @Setter
    private Translation translation;

    @OneToOne(mappedBy = "definition", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private Example example;

}
