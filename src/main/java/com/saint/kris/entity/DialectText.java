package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "dialect_text")
@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
public class DialectText extends Text{
}
