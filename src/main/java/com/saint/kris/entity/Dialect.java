package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;


@Entity
@Getter
@SuperBuilder
@NoArgsConstructor
@DiscriminatorValue("DIALECT")
public class Dialect extends Translation {
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "dialect_languages",
            joinColumns = @JoinColumn(name = "dialect_id"),
            inverseJoinColumns = @JoinColumn(name = "language_id"))
    @Builder.Default
    @JsonManagedReference
    private Collection<Language> languages = new ArrayList<>();
}
