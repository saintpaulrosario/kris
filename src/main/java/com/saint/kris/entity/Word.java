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

@Getter
@Setter
@Entity
@Table(indexes = {
        @Index(name = "idx_word_sku_unq", columnList = "sku", unique = true)
})
@SuperBuilder
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class Word extends Identifier {

    @ManyToMany(mappedBy = "words", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    @JsonManagedReference
    private Collection<Image> images = new ArrayList<>();;
}
