package com.saint.kris.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Table(name = "script_payload")
@SuperBuilder
@Entity
@NoArgsConstructor
@Getter
@Setter
public class ScriptPayload extends Payload{
}
