package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "example")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class Example extends Text {

}
