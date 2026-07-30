package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Table(name = "script")
@Entity
@Getter
@SuperBuilder
@NoArgsConstructor
public class Script extends Instruction {
}
