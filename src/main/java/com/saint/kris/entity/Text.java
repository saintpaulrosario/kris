package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Entity
@Table(name = "Text",uniqueConstraints = {
        @UniqueConstraint(name = "uc_text_script_word", columnNames = {"script_id", "word_id"}),
        @UniqueConstraint(name = "uc_text_ordinal_script_type", columnNames = {"ordinal", "script_id","type"})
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
public class Text extends Identifier {

    @Column(name = "type", insertable = false, updatable = false)
    @EqualsAndHashCode.Include
    private String type;


    @ManyToOne(cascade = CascadeType.ALL, optional = false,fetch = FetchType.LAZY)
    @JoinColumn(name = "word_id", nullable = false)
    private Word word;

    @OneToMany(mappedBy = "text", cascade = CascadeType.ALL,
            orphanRemoval = true,fetch = FetchType.LAZY)
    @Builder.Default
    private Collection<Content> contents = new ArrayList<>();

    @ManyToOne(cascade = CascadeType.ALL, optional = false,fetch = FetchType.LAZY)
    @JoinColumn(name = "script_id", nullable = false)
    private Script script;
}
