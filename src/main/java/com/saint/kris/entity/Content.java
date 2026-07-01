package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

//@Table(name = "Content", uniqueConstraints = {
//        @UniqueConstraint(name = "uc_content_row_ordinal_lang", columnNames = {"row", "ordinal", "language_id"})
//})
@Table(name = "content", indexes = {
        @Index(name = "idx_content_ordinal", columnList = "ordinal"),
        @Index(name = "idx_content_payload", columnList = "payload")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uc_content_ordinal_payload_script", columnNames = {"ordinal", "payload", "script_id"}),
})
@Entity
@Getter
@Setter
@SuperBuilder
@RequiredArgsConstructor
// TODO make body generic
public class Content extends BaseIdentifier {

    @Column(name = "payload")
    private String payload;
    private Integer rank;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "content_dialects",
            joinColumns = @JoinColumn(name = "content_id"),
            inverseJoinColumns = @JoinColumn(name = "dialect_id"))
    @Builder.Default
    private List<Dialect> dialects = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "content_languages",
            joinColumns = @JoinColumn(name = "content_id"),
            inverseJoinColumns = @JoinColumn(name = "language_id"))
    @Builder.Default
    private List<Language> languages = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "content_types",
            joinColumns = @JoinColumn(name = "content_id"),
            inverseJoinColumns = @JoinColumn(name = "type_id"))
    @Builder.Default
    private List<Element> elements = new ArrayList<>();


    @ManyToOne(cascade = {CascadeType.ALL})
    @JoinColumn(name = "root_id")
    private Word root;

    @ManyToOne(cascade = {CascadeType.ALL})
    @JoinColumn
    private Script script;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "content_sounds",
            joinColumns = @JoinColumn(name = "content_id"),
            inverseJoinColumns = @JoinColumn(name = "sound_id"))
    @Builder.Default
    private List<Sound> sounds = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "content_examples",
            joinColumns = @JoinColumn(name = "content_id"),
            inverseJoinColumns = @JoinColumn(name = "example_id"))
    @Builder.Default
    private List<Example> examples = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "content_words",
            joinColumns = @JoinColumn(name = "content_id"),
            inverseJoinColumns = @JoinColumn(name = "word_id"))
    @Builder.Default
    private List<Word> words = new ArrayList<>();

    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "text_id", nullable = false)
    private Text text;

}
