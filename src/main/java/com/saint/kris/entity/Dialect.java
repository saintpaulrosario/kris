package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "dialect")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class Dialect extends Word {

    @ManyToMany(mappedBy = "dialects", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    private List<Content> contents = new ArrayList<>();

    @ManyToMany(mappedBy = "dialects", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    private List<Sound> sounds = new ArrayList<>();

//    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
//    @JoinColumn(name = "script_id", nullable = false)
//    @Builder.Default
//    private List<Script> scripts = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "language_id", nullable = false)
    @Builder.Default
    private List<Language> languages = new ArrayList<>();

}
