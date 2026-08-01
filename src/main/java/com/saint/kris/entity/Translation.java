package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Entity
@Table(name = "translation")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class Translation extends Word {

    @OneToMany(mappedBy = "translation", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    @Builder.Default
    private Collection<TranslationText> texts = new ArrayList<>();

    @ManyToMany(mappedBy = "translations", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    private Collection<Example> examples = new ArrayList<>();

}
