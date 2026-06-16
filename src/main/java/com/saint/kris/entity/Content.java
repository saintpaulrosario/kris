package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.saint.kris.model.Types;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Table(name = "content", uniqueConstraints = {
        @UniqueConstraint(name = "uc_content_ordinal_row", columnNames = {"ordinal", "row"})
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
    @Column(name = "body", nullable = false)
    private String body;

    @Enumerated(EnumType.STRING)
    //@Builder.Default
    private Types type;

    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "text", nullable = false)
    @JsonBackReference
    private Text text;

    @OneToOne(orphanRemoval = true)
    @JoinColumn(name = "language_id")
    private Text language;

    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "word_id", nullable = false)
    private Word word;

// what content type?
}
