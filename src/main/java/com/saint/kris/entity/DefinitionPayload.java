package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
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
    @JsonBackReference
    private Definition definition;
}
