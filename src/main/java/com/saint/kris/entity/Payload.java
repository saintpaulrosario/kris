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
@Table(name = "payload", indexes = {
        @Index(name = "idx_payload_sku_row_rank_script_id", columnList = "sku, row, rank, script_id, value, ordinal, text_id, dialect_id, language_id, content_id, word_id"),
        @Index(name = "idx_payload_rank", columnList = "rank"),
        @Index(name = "idx_payload_ordinal", columnList = "ordinal"),
        @Index(name = "idx_payload_row", columnList = "row"),
        @Index(name = "idx_payload_content_id", columnList = "content_id"),
        @Index(name = "idx_payload_text_id", columnList = "text_id"),
        @Index(name = "idx_payload_value_unq", columnList = "value"),
        @Index(name = "idx_payload_ordinal_value", columnList = "ordinal, value, script_id")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uc_payload_ordinal_rank_script_language_dialect_type", columnNames = {"ordinal", "rank", "script_id", "language_id", "dialect_id", "type"}),
        @UniqueConstraint(name = "uc_payload_ordinal_script_id_value", columnNames = {"ordinal", "script_id", "value"}),
        @UniqueConstraint(name = "uc_payload_value", columnNames = {"value"})
})

@DiscriminatorColumn(
        name = "type",
        discriminatorType = DiscriminatorType.STRING
)
@DiscriminatorValue("WORD")
public class Payload extends Identifier {

    @Column(name = "rank")
    @Positive
    private Integer rank;

    @Column(insertable=false, updatable=false)
    private String type;

    @Column(name = "value", nullable = false)
    private String value;


    @ManyToOne(cascade = CascadeType.ALL,optional = false)
    private Word script;

    @ManyToOne(cascade = {CascadeType.ALL})
    private Word language;

    @ManyToOne(cascade = {CascadeType.ALL})
    private Word dialect;

    @ManyToOne(cascade = CascadeType.ALL,optional = false)
    private Text text;

    @ManyToOne(cascade = CascadeType.ALL,optional = false)
    private Content content;

    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    private Word word;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "payload_sounds",
            joinColumns = @JoinColumn(name = "payload_id"),
            inverseJoinColumns = @JoinColumn(name = "sound_id"))
    @Builder.Default
    private Collection<Sound> sounds = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "payload_examples",
            joinColumns = @JoinColumn(name = "payload_id"),
            inverseJoinColumns = @JoinColumn(name = "example_id"))
    @Builder.Default
    private Collection<Example> examples = new ArrayList<>();

}
