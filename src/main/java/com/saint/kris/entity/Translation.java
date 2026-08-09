package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Entity
@Table(name = "translation", uniqueConstraints = {
        @UniqueConstraint(name = "uc_translation_ordinal", columnNames = {"ordinal"})
})
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class Translation extends Word {

    @Column(name = "ordinal",nullable = false)
    @Positive
    @EqualsAndHashCode.Include
    private Integer ordinal;


//    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
//    @Builder.Default
//    @JsonManagedReference
//    private Collection<TranslationText> texts = new ArrayList<>();

    @ManyToMany(mappedBy = "translations", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    @JsonManagedReference
    private Collection<Image> images = new ArrayList<>();;

    @ManyToMany(mappedBy = "translations", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    @JsonBackReference
    private Collection<Example> examples = new ArrayList<>();
}
