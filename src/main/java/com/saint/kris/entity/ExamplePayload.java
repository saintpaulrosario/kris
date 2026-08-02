package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@Entity
@Table(name = "example_payload")
public class ExamplePayload extends Payload{

    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "example_id", nullable = false)
    @JsonBackReference
    private Example example;

}
