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
@Table(name = "word", schema = "public", indexes = {
        @Index(name = "idx_word_sku", columnList = "sku"),
        @Index(name = "idx_word_ordinal", columnList = "ordinal")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uc_word_sku", columnNames = {"sku"}),
        @UniqueConstraint(name = "uc_word_ordinal_type_maya", columnNames = {"ordinal", "type","maya"}),
        @UniqueConstraint(name = "uc_word_ordinal_maya", columnNames = {"ordinal", "maya"})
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

    @Column(insertable=false, updatable=false)
    @EqualsAndHashCode.Include
    private String type;

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Collection<Payload> payloads = new ArrayList<>();

    @Column(name = "maya")
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private Set<Types> maya = new HashSet<>();

    @ManyToMany(mappedBy = "words", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    private Collection<Example> examples = new ArrayList<>();

    @ManyToMany
    @JoinTable(name = "word_images",
            joinColumns = @JoinColumn(name = "word_id"),
            inverseJoinColumns = @JoinColumn(name = "image_id"))
    @Builder.Default
    private Collection<Image> images = new ArrayList<>();

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true)
    private Collection<Definition> definitions = new ArrayList<>();

}
