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
        @UniqueConstraint(name = "uc_content_ordinal_payload", columnNames = {"ordinal", "payload"}),
        @UniqueConstraint(name = "uc_content_payload", columnNames = {"payload"})
})
@Entity
@Getter
@Setter
@SuperBuilder
@RequiredArgsConstructor
// TODO make body generic
public class Content extends BaseIdentity {

    //private String header;
    @Column(name = "payload", nullable = false)
    private String payload;

    @ManyToOne(cascade = {CascadeType.ALL})
    private Word word;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "text_id")
    private Text text;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "content_types",
            joinColumns = @JoinColumn(name = "content_id"),
            inverseJoinColumns = @JoinColumn(name = "types_id"))
    @Builder.Default
    private List<Text> types = new ArrayList<>();


    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "script_id")
    private Text script;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "content_languages",
            joinColumns = @JoinColumn(name = "content_id"),
            inverseJoinColumns = @JoinColumn(name = "language_id"))
    @Builder.Default
    private List<Text> languages = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "content_dialects",
            joinColumns = @JoinColumn(name = "content_id"),
            inverseJoinColumns = @JoinColumn(name = "text_id"))

    @Builder.Default
    private List<Text> dialects = new ArrayList<>();

    @ManyToMany(mappedBy = "contents", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    private List<Sound> sounds = new ArrayList<>();


// what content type?
}
