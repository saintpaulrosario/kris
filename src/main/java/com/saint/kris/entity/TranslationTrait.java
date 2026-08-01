package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Table(name = "word_trait")
@SuperBuilder
@Entity
@NoArgsConstructor
@Getter
@Setter
public class TranslationTrait extends Trait{
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "word_payload_id")
    private TranslationPayload payload;

    @OneToMany(mappedBy = "trait", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    @Builder.Default
    private Collection<Example> examples = new ArrayList<>();
}
