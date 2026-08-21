package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Table(name = "translation_trait")
@SuperBuilder
@Entity
@NoArgsConstructor
@Getter
@Setter
public class TranslationTrait extends Trait{

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "trait_definition",
            joinColumns = @JoinColumn(name = "trait_id"),
            inverseJoinColumns = @JoinColumn(name = "definition_id"))
    @Builder.Default
    private Collection<Definition> definitions = new ArrayList<>();

}
