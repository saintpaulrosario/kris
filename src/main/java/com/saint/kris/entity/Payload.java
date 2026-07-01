package com.saint.kris.entity;

import jakarta.persistence.*;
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
@Table(name = "payload", indexes = {
        @Index(name = "idx_payload_sku_row_rank,script_id", columnList = "sku, row, rank, script_id, body, ordinal, text_id, dialect_id, language_id, content_id, word_id"),
        @Index(name = "idx_payload_rank", columnList = "rank"),
        @Index(name = "idx_payload_ordinal", columnList = "ordinal"),
        @Index(name = "idx_payload_row", columnList = "row"),
        @Index(name = "idx_payload_content_id", columnList = "content_id"),
        @Index(name = "idx_payload_text_id", columnList = "text_id"),
        @Index(name = "idx_payload_language_id", columnList = "language_id"),
        @Index(name = "idx_payload_body", columnList = "body")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uc_payload_sku_body", columnNames = {"sku", "body"})
})
public class Payload extends BaseIdentifier{
    @Column(name = "row",nullable = false)
    private  Integer row;

    @Column(name = "rank", nullable = false)
    private Integer rank;


    @Column(name = "value", nullable = false,unique = true)
    private String value;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "script_id")
    private Script script;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "language_id")
    private Language language;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "dialect_id")
    private Dialect dialect;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "text_id")
    private Text text;

    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "word_id", nullable = false)
    private Word word;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "root_id")
    private Word root;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "content_id")
    private Content content;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "payload_sound",
            joinColumns = @JoinColumn(name = "payload_id"),
            inverseJoinColumns = @JoinColumn(name = "sound_id"))
    private Collection<Sound> sounds = new ArrayList<>();
}
