package com.saint.kris.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Table(name = "type_trait")
@Getter
@Setter
@SuperBuilder
@Entity
@NoArgsConstructor
public class TypeTrait extends Trait{
}
