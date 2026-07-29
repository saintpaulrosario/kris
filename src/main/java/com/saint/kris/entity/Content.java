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
public class Content extends Identifier {

    @Column(insertable=false, updatable=false)
    private String type;

    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JoinColumn(name = "text_id",nullable = false)
    private Text text;

    @ManyToOne(cascade = {CascadeType.ALL},fetch = FetchType.LAZY)
    @JoinColumn(name = "script_id",nullable = false)
    private Script script;

    @OneToMany(mappedBy = "content", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    private Collection<WordPayload> wordPayloads = new ArrayList<>();

    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "word_id", nullable = false)
    private Word word;



    @ManyToMany(cascade = {CascadeType.PERSIST,
            CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "content_language",
            joinColumns = @JoinColumn(name = "content_id"),
            inverseJoinColumns = @JoinColumn(name = "language_id"))
    private Collection<Language> languages = new ArrayList<>();

}
