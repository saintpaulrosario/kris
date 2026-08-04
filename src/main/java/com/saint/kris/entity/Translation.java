package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Entity
@Table(name = "translation", uniqueConstraints = {
        @UniqueConstraint(name = "uc_translation_ordinal_type", columnNames = {"ordinal","type"})
})
@Getter
@Setter
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type")
@DiscriminatorValue("TRANSLATION")
@SuperBuilder
@NoArgsConstructor
public class Translation extends Word {

    @Column(name = "type",updatable = false)
    private String type;

    @OneToMany(mappedBy = "translation", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    @Builder.Default
    @JsonManagedReference
    private Collection<TranslationText> texts = new ArrayList<>();

    @ManyToMany(mappedBy = "translations", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    @JsonBackReference
    private Collection<Example> examples = new ArrayList<>();
}
