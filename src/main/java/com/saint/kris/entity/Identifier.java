package com.saint.kris.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@MappedSuperclass
@RequiredArgsConstructor
public class Identifier extends BaseAudit{

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false)
    @EqualsAndHashCode.Include
    private UUID id;

    @Column(name = "sku",nullable = false,unique = true)
    @EqualsAndHashCode.Include
    private UUID sku;

    @Column(name = "ordinal",nullable = false)
    @Positive
    @EqualsAndHashCode.Include
    private Integer ordinal;

    @Column(name = "row",nullable = false)
    @ElementCollection
    @Builder.Default
    private Set<Integer> rows = new HashSet<>();

    @PrePersist
    public  void prePersist(){
        this.sku = UUID.randomUUID();
    }
}
