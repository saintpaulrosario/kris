package com.saint.kris.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Table(name = "dialect_content")
@Getter
@Setter
@Entity
@SuperBuilder
@NoArgsConstructor
public class DialectContent extends Content {
}
