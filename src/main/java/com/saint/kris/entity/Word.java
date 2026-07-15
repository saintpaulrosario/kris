package com.saint.kris.entity;

import com.saint.kris.model.Types;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "word", indexes = {
        @Index(name = "idx_word_sku", columnList = "sku"),
        @Index(name = "idx_word_ordinal", columnList = "ordinal"),
        @Index(name = "idx_word_types", columnList = "types"),
        @Index(name = "idx_word_sku_types", columnList = "sku, types"),
        @Index(name = "idx_word_ordinal_types", columnList = "ordinal, types")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uc_word_sku", columnNames = {"sku"}),
        @UniqueConstraint(name = "uc_word_ordinal_type", columnNames = {"ordinal","type"})
})

@Getter
@Setter
@SuperBuilder
@RequiredArgsConstructor
@DiscriminatorColumn(
        name = "type",
        discriminatorType = DiscriminatorType.STRING
)
@DiscriminatorValue("WORD")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class Word extends Identifier {
    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Collection<Text> texts = new ArrayList<>();

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Collection<Content> contents = new ArrayList<>();

    @ManyToMany(mappedBy = "words", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    private Collection<Image> images = new ArrayList<>();

    @Column(insertable=false, updatable=false)
    @EqualsAndHashCode.Include
    private String type;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(name = "types")
    private Set<Types> types = new HashSet<>();

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Collection<Payload> payloads = new ArrayList<>();



//    @ElementCollection
//    @Column(name = "type")
//    @CollectionTable(name = "word_types", joinColumns = @JoinColumn(name = "owner_id"))
//    private Collection<Types> types = new ArrayList<>();

}
