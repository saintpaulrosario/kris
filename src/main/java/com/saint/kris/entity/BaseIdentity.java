package com.saint.kris.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@MappedSuperclass
@RequiredArgsConstructor
public class BaseIdentity extends BaseAudit{

    @Column(name = "sku",nullable = false,unique = true)
    private String sku;

    @Column(name = "ordinal",nullable = false)
    private Integer ordinal;

    @Column(name = "row",unique = true)
    private  Integer row;
}
