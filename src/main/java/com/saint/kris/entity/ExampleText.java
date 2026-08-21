package com.saint.kris.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "example_Text")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class ExampleText extends Text {
}
