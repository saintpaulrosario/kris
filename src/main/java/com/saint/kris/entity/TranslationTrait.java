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
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "word_payload_id")
    @JsonBackReference
    private TranslationPayload payload;

    @OneToMany(mappedBy = "trait", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    @Builder.Default
    @JsonManagedReference
    private Collection<Example> examples = new ArrayList<>();
}
