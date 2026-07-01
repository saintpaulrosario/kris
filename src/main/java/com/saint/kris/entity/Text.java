package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Text", uniqueConstraints = {
        @UniqueConstraint(name = "uc_text_ordinal_script_id", columnNames = {"ordinal", "script_id"})
})
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
//TODO should only have script and langauage
public class Text extends BaseIdentifier {

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "text_types",
            joinColumns = @JoinColumn(name = "text_id"),
            inverseJoinColumns = @JoinColumn(name = "type_id"))
    @Builder.Default
    private List<Element> elements = new ArrayList<>();




//    @OneToMany(mappedBy = "text", cascade = CascadeType.ALL, orphanRemoval = true)
//    @Builder.Default
//    private List<Content> contents = new ArrayList<>();

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "script_id")
    private Script script;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "Text_words",
            joinColumns = @JoinColumn(name = "text_id"),
            inverseJoinColumns = @JoinColumn(name = "word_id"))
    @Builder.Default
    private List<Word> words = new ArrayList<>();

    @OneToMany(mappedBy = "text", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Content> contents = new ArrayList<>();

}
