package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;

@Table(name = "script", uniqueConstraints = {
        @UniqueConstraint(name = "uc_script_ordinal", columnNames = {"ordinal"})
})
@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class Script extends Word {

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    @Builder.Default
    @JsonManagedReference
    private Collection<TranslationText> texts = new ArrayList<>();

    @ManyToMany(mappedBy = "scripts", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    private Collection<Language> languages = new ArrayList<>();
}