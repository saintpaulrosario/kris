package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Table(name = "language")
@Entity
@SuperBuilder
@Getter
@Setter
@NoArgsConstructor
public class Language extends Word{
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "language_id")
    @Builder.Default
    private List<Script> scripts = new ArrayList<>();
}
