package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Entity
@Getter
@Setter
@SuperBuilder(builderMethodName = "textBuilder")
@NoArgsConstructor
@AllArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Text extends Identifier {
    @ManyToOne(cascade = CascadeType.ALL, optional = false,fetch = FetchType.LAZY)
    @JoinColumn(name = "script_id", nullable = false)
    @JsonBackReference
    private Script script;

    @ManyToOne(cascade = CascadeType.ALL, optional = false,fetch = FetchType.LAZY)
    @JoinColumn(name = "word_id", nullable = false)
    @JsonBackReference
    private Word word;
//
//    @OneToMany(mappedBy = "text", cascade = CascadeType.ALL,
//            orphanRemoval = true,fetch = FetchType.LAZY)
//    @Builder.Default
//    @JsonManagedReference
//    private Collection<Content> contents = new ArrayList<>();
}
