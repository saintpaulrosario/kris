package com.saint.kris.entity;

import com.saint.kris.model.Types;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.apache.poi.ss.formula.functions.T;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "word")

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class Word extends Instruction {

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    private Collection<WordPayload> payloads = new ArrayList<>();

    @ManyToMany(mappedBy = "words", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    private Collection<Example> examples = new ArrayList<>();

    @OneToMany(mappedBy = "script", cascade = CascadeType.ALL,
            orphanRemoval = true,fetch = FetchType.LAZY)
    private Collection<WordContent> contents = new ArrayList<>();

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    private Collection<WordText> texts = new ArrayList<>();

}
