package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Table(name = "type")
@Getter
@Entity
@SuperBuilder
@NoArgsConstructor
public class Type extends Word{
    @ManyToMany(mappedBy = "types", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    private Collection<Trait> traits = new ArrayList<>();
}
