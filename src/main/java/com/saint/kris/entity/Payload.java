package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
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
@Table(name = "payload", indexes = {
        @Index(name = "idx_payload_sku_row_rank_script_id",
                columnList = "sku, row, rank, script_id, value, ordinal, text_id, dialect_id, language_id, content_id, word_id"),
        @Index(name = "idx_payload_rank", columnList = "rank"),
        @Index(name = "idx_payload_ordinal", columnList = "ordinal"),
        @Index(name = "idx_payload_row", columnList = "row"),
        @Index(name = "idx_payload_content_id", columnList = "content_id"),
        @Index(name = "idx_payload_text_id", columnList = "text_id"),
        @Index(name = "idx_payload_value", columnList = "value")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uc_payload_sku_value", columnNames = {"sku", "value"}),
        @UniqueConstraint(name = "uc_payload_ordinal_row", columnNames = {"ordinal", "row", "script_id", "language_id", "dialect_id", "text_id", "word_id", "root_id", "content_id", "value", "rank"}),
        @UniqueConstraint(name = "uc_payload_value_rank_content_id", columnNames = {"value", "rank", "content_id"}),
        @UniqueConstraint(name = "uc_payload_value_script_id", columnNames = {"value", "script_id", "language_id", "dialect_id", "text_id"})
})
public class Payload extends BaseIdentifier{
    @Column(name = "row",nullable = false)
    private  Integer row;

    @Column(name = "rank", nullable = false)
    private Integer rank;

    @Column(name = "value", nullable = false)
    private String value;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "script_id",nullable = false)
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
    private Payload root;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "content_id")
    private Content content;

    @ManyToMany(mappedBy = "payloads", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    private Collection<Sound> sounds = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "payload_example",
            joinColumns = @JoinColumn(name = "payload_id"),
            inverseJoinColumns = @JoinColumn(name = "example_id"))
    @Builder.Default
    private Collection<Example> examples = new ArrayList<>();
}
