package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Entity
@Getter
@SuperBuilder
@NoArgsConstructor
public class Script extends Word {
    @ManyToMany(mappedBy = "scripts",fetch = FetchType.LAZY)
    private Collection<Language> languages = new ArrayList<>();

    @OneToMany(mappedBy = "scrip", cascade = CascadeType.ALL,
            orphanRemoval = true,fetch = FetchType.LAZY)
    private Collection<Text> texts = new ArrayList<>();
}
