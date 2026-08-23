package com.saint.kris.entity;


import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Table(name = "example_trait")
@SuperBuilder
@Entity
@NoArgsConstructor
@Getter
@Setter
public class ExampleTrait extends Trait {
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "example_trait_audio",
            joinColumns = @JoinColumn(name = "trait_id"),
            inverseJoinColumns = @JoinColumn(name = "audio_id"))
    @Builder.Default
    private Collection<Audio> audios = new ArrayList<>();
}
