package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@SuperBuilder
@Entity
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
@Getter
@Setter
public abstract class Trait extends Identifier {

    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JoinColumn(name = "payload_id",nullable = false)
    @JsonBackReference
    private Payload payload;

    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JoinColumn(name = "dialect_id",nullable = false)
    @JsonBackReference
    private Dialect dialect;


    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "trait_audio",
            joinColumns = @JoinColumn(name = "trait_id"),
            inverseJoinColumns = @JoinColumn(name = "audio_id"))
    @Builder.Default
    @JsonManagedReference
    private Collection<Audio> audios = new ArrayList<>();



//    @ManyToMany(cascade = {CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
//    @JoinTable(name = "traint_type",
//            joinColumns = @JoinColumn(name = "trait_id"),
//            inverseJoinColumns = @JoinColumn(name = "type_id"))
//    @Builder.Default
//    private Collection<Type> types = new ArrayList<>();

    // exmaples
    // should be fetched based on the type

}
