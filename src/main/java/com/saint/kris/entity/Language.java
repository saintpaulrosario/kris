package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "language")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
//@DiscriminatorValue("LANGUAGE")
public class Language extends Word{

}
