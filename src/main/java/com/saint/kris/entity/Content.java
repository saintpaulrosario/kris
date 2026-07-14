package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Table(name = "content", uniqueConstraints = {
        @UniqueConstraint(name = "uc_content_text_script_language_word", columnNames = {"text_id", "script_id", "language_id", "word_id"}),
        @UniqueConstraint(name = "uc_content_ordinal_script_id", columnNames = {"ordinal", "script_id", "language_id"})
})
@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Content extends Identifier {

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

}
