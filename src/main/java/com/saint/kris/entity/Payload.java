package com.saint.kris.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@Entity
@Table(name = "payload", schema = "public", indexes = {
        @Index(name = "idx_payload_sku_rank_script_id", columnList = "sku,rank, script_id, value, ordinal, text_id, dialect_id, language_id, content_id, word_id"),
        @Index(name = "idx_payload_rank", columnList = "rank"),
        @Index(name = "idx_payload_ordinal", columnList = "ordinal"),
        @Index(name = "idx_payload_content_id", columnList = "content_id"),
        @Index(name = "idx_payload_text_id", columnList = "text_id"),
        @Index(name = "idx_payload_value_unq", columnList = "value")
}, uniqueConstraints = {
       // @UniqueConstraint(name = "uc_payload_ordinal_rank", columnNames = {"ordinal", "rank", "script_id", "value"})
})
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(
        name = "type",
        discriminatorType = DiscriminatorType.STRING
)
public class Payload extends Identifier {

    @Column(insertable=false, updatable=false)
    private String type;

    @Column(name = "value", nullable = false)
    private String value;

    @ManyToOne(cascade = CascadeType.ALL,optional = false)
    private Script script;

    @ManyToOne(cascade = CascadeType.ALL,optional = false)
    private Text text;

    @ManyToOne(cascade = CascadeType.ALL, optional = false,fetch = FetchType.LAZY)
    @JoinColumn(name = "content_id", nullable = false)
    private Content content;

    @ManyToOne(cascade = CascadeType.ALL, optional = false,fetch = FetchType.LAZY)
    private Word word;

    @ManyToOne(cascade = {CascadeType.ALL},fetch = FetchType.LAZY)
    private Content root;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "payload_sounds",
            joinColumns = @JoinColumn(name = "payload_id"),
            inverseJoinColumns = @JoinColumn(name = "sound_id"))
    @Builder.Default
    private Collection<Sound> sounds = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "payload_examples",
            joinColumns = @JoinColumn(name = "payload_id"),
            inverseJoinColumns = @JoinColumn(name = "example_id"))
    @Builder.Default
    private Collection<Example> examples = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "payload_language",
            joinColumns = @JoinColumn(name = "payload_id"),
            inverseJoinColumns = @JoinColumn(name = "word_id"))
    @Builder.Default
    private Collection<Language> languages = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "payload_dialects",
            joinColumns = @JoinColumn(name = "payload_id"),
            inverseJoinColumns = @JoinColumn(name = "word_id"))
    @Builder.Default
    private Collection<Dialect> dialects = new ArrayList<>();

    @OneToMany(mappedBy = "payload", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    private Collection<Trait> traits = new ArrayList<>();
}
