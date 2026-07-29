package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Entity
@Table(name = "instruction", schema = "public", indexes = {
        @Index(name = "idx_instruction_sku", columnList = "sku"),
        @Index(name = "idx_instruction_ordinal", columnList = "ordinal")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uc_instruction_sku", columnNames = {"sku"}),
        @UniqueConstraint(name = "uc_instruction_ordinal", columnNames = {"ordinal"}),
})

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Instruction extends Identifier {

    @OneToMany(mappedBy = "script", cascade = CascadeType.ALL,
            orphanRemoval = true,fetch = FetchType.LAZY)
    private Collection<Content> contents = new ArrayList<>();

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    private Collection<Text> texts = new ArrayList<>();
}
