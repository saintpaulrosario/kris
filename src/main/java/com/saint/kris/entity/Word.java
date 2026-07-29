package com.saint.kris.entity;

import com.saint.kris.model.Types;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.apache.poi.ss.formula.functions.T;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "word", schema = "public", indexes = {
        @Index(name = "idx_word_sku", columnList = "sku"),
        @Index(name = "idx_word_ordinal", columnList = "ordinal")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uc_word_sku", columnNames = {"sku"}),
        @UniqueConstraint(name = "uc_word_ordinal", columnNames = {"ordinal"}),
})

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@DiscriminatorColumn(
        name = "type",
        discriminatorType = DiscriminatorType.STRING
)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Word extends Identifier {

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    private Collection<Text> texts = new ArrayList<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "word_images",
            joinColumns = @JoinColumn(name = "word_id"),
            inverseJoinColumns = @JoinColumn(name = "image_id"))
    private  Collection<Image> images = new ArrayList<>();

    @OneToMany(mappedBy = "script", cascade = CascadeType.ALL,
            orphanRemoval = true,fetch = FetchType.LAZY)
    private Collection<Content> contents = new ArrayList<>();

}
