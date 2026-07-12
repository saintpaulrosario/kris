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
        @UniqueConstraint(name = "uc_payload_ordinal_type", columnNames = {"ordinal", "type", "script_id", "language_id", "dialect_id"})
})

@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(
        name = "type",
        discriminatorType = DiscriminatorType.STRING
)
@DiscriminatorValue("PAYLOAD")
public class Payload extends BaseIdentifier{
    @Column(name = "row",nullable = false)
    @Positive
    private  Integer row;

    @Column(name = "rank", nullable = false)
    @Positive
    private Integer rank;

    @Column(name = "type", insertable = false, updatable = false)
    @EqualsAndHashCode.Include
    private String type;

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

    @ManyToMany(mappedBy = "payload", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    private Collection<Example> examples = new ArrayList<>();

}
