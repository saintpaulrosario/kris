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

@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@DiscriminatorValue("DIALECT")
public class Dialect extends Word {
    @ManyToMany(mappedBy = "dialects", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    private List<Sound> sounds = new ArrayList<>();

    @OneToMany(mappedBy = "dialect", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Payload> payloads = new LinkedHashSet<>();


//    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
//    @JoinColumn(name = "language_id", nullable = false)
//    @Builder.Default
//    private List<Language> languages = new ArrayList<>();

}
