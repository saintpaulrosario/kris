package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "Text", uniqueConstraints = {
        @UniqueConstraint(name = "uc_text_script_word", columnNames = {"script_id","word_id"})
})
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
//TODO should only have script and langauage
public class Text extends BaseIdentifier {


    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "script_id", nullable = false)
    private Script script;

    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "word_id", nullable = false)
    private Word word;

    @OneToMany(mappedBy = "text", cascade = CascadeType.ALL, orphanRemoval = true)
    private Collection<Content> contents = new ArrayList<>();

}
