package com.saint.kris.entity;


import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BaseIdentifier  extends BaseAudit{
    @Id
    private Long id;
}
