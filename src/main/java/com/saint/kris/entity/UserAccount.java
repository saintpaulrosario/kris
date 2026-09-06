package com.saint.kris.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class UserAccount extends Identifier {

    @Column(name = "alias",unique = true,nullable = false)
    private String alias;

    @Column(name = "principal",unique = true,nullable = false)
    private UUID principal;

    private String name;
    private String email;
    private String phone;
}
