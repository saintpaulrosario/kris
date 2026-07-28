package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@Getter
@SuperBuilder
@NoArgsConstructor
@DiscriminatorValue("DEFINITION")
public class Definition extends Word {
    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "definition_word_id")
    private Word word;

}
