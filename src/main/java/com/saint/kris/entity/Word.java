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
@Table(name = "word", uniqueConstraints = {
        @UniqueConstraint(name = "uc_word_sku", columnNames = {"sku"}),
        @UniqueConstraint(name = "uc_word_ordinal_type", columnNames = {"ordinal", "type"})
})

@Getter
@Setter
@SuperBuilder
@RequiredArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Word extends BaseIdentifier {

    @Column(name = "type", insertable = false, updatable = false)
    @EqualsAndHashCode.Include
    private String type;

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Collection<Text> texts = new ArrayList<>();

    @ManyToMany(mappedBy = "words", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    private Collection<Image> images = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private Collection<Types> types = new HashSet<>();

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Collection<Payload> payloads = new ArrayList<>();

}
