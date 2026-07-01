package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "script")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
//@DiscriminatorValue("SCRIPT")
public class Script extends Word{

}
