package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Getter
@Setter
@Entity
@Table(indexes = {
        @Index(name = "idx_word_sku_unq", columnList = "sku", unique = true),
        @Index(name = "idx_word_ordinal_unq", columnList = "ordinal", unique = true)
}, uniqueConstraints = {
        @UniqueConstraint(name = "uc_word_ordinal", columnNames = {"ordinal"}),
        @UniqueConstraint(name = "uc_word_sku", columnNames = {"sku"})
})
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
@SuperBuilder
@NoArgsConstructor
public abstract class Word extends Identifier {

    @Column(name = "ordinal")
    @Positive
    @EqualsAndHashCode.Include
    private Integer ordinal;

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    @Builder.Default
    @JsonManagedReference
    private Collection<Text> texts = new ArrayList<>();

}
