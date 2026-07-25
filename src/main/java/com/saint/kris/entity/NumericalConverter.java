package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.RequiredArgsConstructor;
import lombok.experimental.SuperBuilder;

@Table(name = "converter")
@Entity
@SuperBuilder
@RequiredArgsConstructor
public class NumericalConverter extends Identifier {

}
