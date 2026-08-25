package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Table(name = "definition_trait")
@SuperBuilder
@Entity
@NoArgsConstructor
@Getter
@Setter
public class DefinitionTrait extends Trait{
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH,
            CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "definition_trait_audio",
            joinColumns = @JoinColumn(name = "trait_id"),
            inverseJoinColumns = @JoinColumn(name = "audio_id"))
    @Builder.Default
    @JsonManagedReference
    private Collection<Audio> audios = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH,
            CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "definition_trait_example",
            joinColumns = @JoinColumn(name = "trait_id"),
            inverseJoinColumns = @JoinColumn(name = "example_id"))
    @Builder.Default
    //@JsonManagedReference
    private Collection<Example> examples = new ArrayList<>();
}
