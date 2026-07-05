package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

//@Table(name = "Content", uniqueConstraints = {
//        @UniqueConstraint(name = "uc_content_row_ordinal_lang", columnNames = {"row", "ordinal", "language_id"})
//})
@Table(name = "content", uniqueConstraints = {
        @UniqueConstraint(name = "uc_content_ordinal_text_script_language_word",
                columnNames = {"ordinal", "text_id", "script_id", "language_id", "word_id"})
})
@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
// TODO make body generic
public class Content extends BaseIdentifier {

//    @ManyToOne(cascade = CascadeType.ALL, optional = false)
//    @JoinColumn(name = "text_id", nullable = false)
//    private Text text;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "text_id",nullable = false)
    private Text text;


    @ManyToOne(cascade = {CascadeType.ALL})
    @JoinColumn(name = "script_id",nullable = false)
    private Script script;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "language_id")
    private Language language;

    @OneToMany(mappedBy = "content", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Collection<Payload> payloads = new ArrayList<>();

    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "word_id", nullable = false)
    private Word word;

    @ManyToMany
    @JoinTable(name = "content_elements",
            joinColumns = @JoinColumn(name = "content_id"),
            inverseJoinColumns = @JoinColumn(name = "element_id"))
    @Builder.Default
    private Collection<Element> elements = new ArrayList<>();

}
