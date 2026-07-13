package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@Entity
@Table(name = "payload", indexes = {
        @Index(name = "idx_payload_sku_row_rank_script_id", columnList = "sku, row, rank, script_id, value, ordinal, text_id, dialect_id, language_id, content_id, word_id"),
        @Index(name = "idx_payload_rank", columnList = "rank"),
        @Index(name = "idx_payload_ordinal", columnList = "ordinal"),
        @Index(name = "idx_payload_row", columnList = "row"),
        @Index(name = "idx_payload_content_id", columnList = "content_id"),
        @Index(name = "idx_payload_text_id", columnList = "text_id"),
        @Index(name = "idx_payload_value_unq", columnList = "value")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uc_payload_ordinal_rank_type", columnNames = {"ordinal", "rank", "script_id", "language_id", "dialect_id","type"})
})

@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Payload extends BaseIdentifier{
    @Column(name = "row",nullable = false)
    @Positive
    private  Integer row;

    @Column(name = "rank", nullable = false)
    @Positive
    private Integer rank;


    @Column(name = "value", nullable = false)
    private String value;

    @ManyToOne(cascade = CascadeType.ALL,optional = false)
    @JoinColumn(name = "script_id",nullable = false)
    private Word script;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "language_id")
    private Word language;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "dialect_id")
    private Word dialect;

    @ManyToOne(cascade = CascadeType.ALL,optional = false)
    @JoinColumn(name = "text_id")
    private Text text;


    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "root_id")
    private Payload root;

    @ManyToOne(cascade = CascadeType.ALL,optional = false)
    @JoinColumn(name = "content_id")
    private Content content;

    @ManyToMany(mappedBy = "payloads", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    private Collection<Sound> sounds = new ArrayList<>();

    @ManyToMany(mappedBy = "examplePayloads", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    private Collection<Example> examples = new ArrayList<>();

    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "word_id", nullable = false)
    private Word word;

}
