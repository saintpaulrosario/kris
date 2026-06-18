package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Table(name = "language")
@Entity
@SuperBuilder
@Getter
@Setter
@NoArgsConstructor
public class Language extends Word{

    @Builder.Default
    @ManyToMany(mappedBy = "languages", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    private List<Script> scripts = new ArrayList<>();

    @OneToMany(mappedBy = "language", orphanRemoval = true)
    private Set<Dialect> dialects = new LinkedHashSet<>();
}
