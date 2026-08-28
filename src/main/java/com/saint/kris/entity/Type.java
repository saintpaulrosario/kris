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

@Table(name = "type")
@Getter
@Entity
@SuperBuilder
@NoArgsConstructor
public class Type extends Word{

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH,
            CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "type_subType",
            joinColumns = @JoinColumn(name = "type_id"),
            inverseJoinColumns = @JoinColumn(name = "subType_id"))
    @Builder.Default
    @JsonBackReference
    private Collection<Type> subTypes = new ArrayList<>();

    @OneToMany(mappedBy = "type",
            cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    @JsonManagedReference
    private Collection<Example> examples = new ArrayList<>();

    @OneToMany(mappedBy = "type",
            cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    @JsonManagedReference
    private Collection<Trait> traits = new ArrayList<>();

    @OneToMany(mappedBy = "type", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    @JsonManagedReference
    private Collection<Definition> definitions = new ArrayList<>();

    @ManyToMany(mappedBy = "types", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JsonManagedReference
    private Collection<Payload> payloads = new ArrayList<>();

}
