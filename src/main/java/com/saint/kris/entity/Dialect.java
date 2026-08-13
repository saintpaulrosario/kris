package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;


@Entity
@Table(name = "Dialect", uniqueConstraints = {
        @UniqueConstraint(name = "uc_dialect_ordinal", columnNames = {"ordinal"})
})
@Getter
@SuperBuilder
@NoArgsConstructor
public class Dialect extends Word {

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    @Builder.Default
    @JsonManagedReference
    private Collection<TranslationText> texts = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "dialect_languages",
            joinColumns = @JoinColumn(name = "dialect_id"),
            inverseJoinColumns = @JoinColumn(name = "language_id"))

    @Builder.Default
    @JsonManagedReference
    private Collection<Language> languages = new ArrayList<>();
}
