package com.saint.kris.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@MappedSuperclass
@RequiredArgsConstructor
public class BaseIdentifier extends BaseAudit{

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false)
    private UUID id;

    @Column(name = "sku",nullable = false,unique = true)
    @EqualsAndHashCode.Include
    private UUID sku;

    @Column(name = "ordinal",nullable = false)
    @Positive
    @EqualsAndHashCode.Include
    private Integer ordinal;

    @PrePersist
    public  void prePersist(){
        this.sku = UUID.randomUUID();
    }
}
