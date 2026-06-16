package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.data.domain.Auditable;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "word")
@Getter
@Setter
@SuperBuilder
@RequiredArgsConstructor
public class Word extends BaseAudit {

    @Column(name = "sku",nullable = false,unique = true)
    private String sku;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    // maybe use a join table?
    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL)
    @Builder.Default
    @JsonManagedReference
    private List<Text> texts = new ArrayList<>();

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Content> contents = new ArrayList<>();

}
