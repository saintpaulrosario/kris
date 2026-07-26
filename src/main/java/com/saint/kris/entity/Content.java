package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Table(name = "content", schema = "public", uniqueConstraints = {
        @UniqueConstraint(name = "uc_content_ordinal_script_language_type", columnNames = {"ordinal", "script_id", "language_id","type"})
})
@Entity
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
public class Content extends Identifier {

    @Column(insertable=false, updatable=false)
    private String type;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "text_id",nullable = false)
    private Text text;


    @ManyToOne(cascade = {CascadeType.ALL})
    @JoinColumn(name = "script_id",nullable = false)
    private Word script;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "language_id")
    private Word language;

    @OneToMany(mappedBy = "content", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Collection<Payload> payloads = new ArrayList<>();

    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "word_id", nullable = false)
    private Word word;

    @ManyToMany
    @JoinTable(name = "content_type",
            joinColumns = @JoinColumn(name = "content_id"),
            inverseJoinColumns = @JoinColumn(name = "type_id"))
    @Builder.Default
    private Collection<Type> types = new ArrayList<>();

    @Column(name = "value", nullable = false)
    private String value;

    @ManyToOne(cascade = {CascadeType.ALL})
    private Word root;
}
