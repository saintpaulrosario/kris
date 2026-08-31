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

    @ManyToMany(mappedBy = "types")
    @JsonManagedReference
    private Collection<Word> words = new ArrayList<>();

    @ManyToMany(mappedBy = "types", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JsonManagedReference
    private Collection<Payload> payloads = new ArrayList<>();

}
