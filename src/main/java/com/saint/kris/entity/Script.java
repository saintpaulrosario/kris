package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Entity
@Getter
@SuperBuilder
@NoArgsConstructor
@DiscriminatorValue("SCRIPT")
public class Script extends Translation {

    @ManyToMany(mappedBy = "scripts", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    private Collection<Language> languages = new ArrayList<>();
}