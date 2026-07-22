package com.saint.kris.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Table(name = "type",schema = "public")
@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class Type extends Identifier {
    private String value;
}
