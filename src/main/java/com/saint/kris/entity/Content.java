package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Table(name = "Content", uniqueConstraints = {
        @UniqueConstraint(name = "uc_content_row_ordinal_lang", columnNames = {"row", "ordinal", "language_id"})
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

//    @ManyToOne(cascade = CascadeType.ALL, optional = false)
//    @JoinColumn(name = "text", nullable = false)
//    @JsonBackReference
//    private Text text;

    @ManyToOne(cascade = {CascadeType.ALL})
    private Word word;

    @ManyToOne(cascade = {CascadeType.ALL})
    private Text dialect;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "script_id")
    private Text script;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "language_id")
    private Text language;

// what content type?
}
