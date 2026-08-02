package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;


@Entity
@Getter
@SuperBuilder
@RequiredArgsConstructor
@DiscriminatorValue("SOUND")
public class Sound extends Medium {

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "sound_dialect",
            joinColumns = @JoinColumn(name = "sound_id"),
            inverseJoinColumns = @JoinColumn(name = "dialect_id"))
    @Builder.Default
    @JsonManagedReference
    private Collection<Dialect> dialects = new ArrayList<>();

//    @ManyToMany(mappedBy = "sounds", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
//    private Collection<Payload> payloads = new ArrayList<>();
//
//    @ManyToMany(mappedBy = "sounds", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
//    private Collection<Example> examplePayloads = new ArrayList<>();

}
