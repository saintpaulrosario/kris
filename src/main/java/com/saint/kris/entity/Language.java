package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Table(name = "language")
@Entity
@SuperBuilder
@Getter
@Setter
@NoArgsConstructor
public class Language extends BaseIdentity{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(nullable = false)
    private Long id;

    @OneToOne(cascade = CascadeType.ALL, optional = false, orphanRemoval = true)
    @JoinColumn(name = "script_id", nullable = false, unique = true)
    private Script script;
// script -> many ways of scribing the script

}
