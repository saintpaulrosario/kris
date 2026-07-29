package com.saint.kris.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Table(name = "trait")
@SuperBuilder
@Entity
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(
        name = "type",
        discriminatorType = DiscriminatorType.STRING
)
@Getter
@Setter
@DiscriminatorValue("WORD")
public class Trait extends Identifier {

    @Column(name = "rank", nullable = false)
    @Positive
    private Integer rank;

    @Column(insertable=false, updatable=false)
    private String type;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "language_id")
    private Language language;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "dialect_id")
    private Dialect dialect;

    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "payload_id", nullable = false)
    private Payload payload;

    @OneToMany(mappedBy = "trait", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Collection<Definition> definitions = new ArrayList<>();

}
