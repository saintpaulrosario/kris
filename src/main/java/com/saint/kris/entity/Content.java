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

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(nullable = false)
    private Long id;

    //private String header;
    @Column(name = "payload", nullable = false)
    private String payload;

    @ManyToOne(cascade = {CascadeType.ALL})
    private Word word;

//    @ManyToOne(cascade = {CascadeType.ALL})
//    private Text dialect;



//    @ManyToOne(cascade = CascadeType.ALL)
//    @JoinColumn(name = "script_id")
//    private Text script;
//
//    @ManyToOne(cascade = CascadeType.ALL)
//    @JoinColumn(name = "language_id")
//    private Text language;



    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "text_id")
    private Text text;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "content_type",
            joinColumns = @JoinColumn(name = "content_id"),
            inverseJoinColumns = @JoinColumn(name = "types_id"))
    @Builder.Default
    private List<Text> types = new ArrayList<>();

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "script_id")
    private Text script;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Text> languages = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Text> dialect = new ArrayList<>();

// what content type?
}
