package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.*;

@Entity
@Getter
@SuperBuilder
@NoArgsConstructor
public class Example extends Word {


    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "example_images",
            joinColumns = @JoinColumn(name = "example_id"),
            inverseJoinColumns = @JoinColumn(name = "image_id"))
    @Setter
    @JsonManagedReference
    private Collection<Image> images = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "Example_word",
            joinColumns = @JoinColumn(name = "example_id"),
            inverseJoinColumns = @JoinColumn(name = "words_id"))
    @JsonManagedReference
    private Collection<Translation> translations = new ArrayList<>();

    @OneToMany(mappedBy = "example", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private Collection<ExamplePayload> payloads = new ArrayList<>();

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "trait_id")
    @JsonBackReference
    private Trait trait;
}
