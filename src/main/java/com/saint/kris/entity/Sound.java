package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;


@Table(name = "sound")
@Entity
@Getter
@SuperBuilder
@RequiredArgsConstructor
public class Sound extends Medium {
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "sound_dialect",
            joinColumns = @JoinColumn(name = "sound_id"),
            inverseJoinColumns = @JoinColumn(name = "dialect_id"))
    @Builder.Default
    @JsonManagedReference
    private Collection<Dialect> dialects = new ArrayList<>();



    @ManyToMany(mappedBy = "sounds", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH},
            fetch = FetchType.LAZY)
    @JsonManagedReference
    private Collection<Payload> payloads = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "sound_language",
            joinColumns = @JoinColumn(name = "sound_id"),
            inverseJoinColumns = @JoinColumn(name = "language_id"))
    @Builder.Default
    @JsonManagedReference
    private Collection<Language> languages = new ArrayList<>();

//
//    @ManyToMany(mappedBy = "sounds", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
//    private Collection<Example> examplePayloads = new ArrayList<>();

}
