package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Entity
@Table(name = "Text", schema = "public", indexes = {
        @Index(name = "idx_text_ordinal_text", columnList = "ordinal, text"),
        @Index(name = "idx_text_ordinal_type_text", columnList = "ordinal, type, text")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uc_text_ordinal_script_id", columnNames = {"ordinal", "script_id", "text"})
})
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(
        name = "type",
        discriminatorType = DiscriminatorType.STRING
)
@DiscriminatorValue("WORD")
public class Text extends Identifier {

    @Column(name = "type", insertable = false, updatable = false)
    @EqualsAndHashCode.Include
    private String type;

    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "script_id", nullable = false)
    private Word script;

    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "word_id", nullable = false)
    private Word word;

    @OneToMany(mappedBy = "text", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Collection<Content> contents = new ArrayList<>();

    @Column(name = "text",unique = true,nullable = false)
    private String text;

}
