package com.saint.kris.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Table(name = "script_text")
@Getter
@Setter
@SuperBuilder
@Entity
@NoArgsConstructor
public class ScriptText extends Text{
}
