package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@Entity
@Table(name = "definition_payload")
public class DefinitionPayload extends Payload{
    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "definition_id", nullable = false)
    private Definition definition;
}
