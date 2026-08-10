package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Getter
@Setter
@Entity
@SuperBuilder(builderMethodName = "contentBuilder")
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public  class Content extends Identifier {

    @Column(name = "ordinal",nullable = false)
    @Positive
    @EqualsAndHashCode.Include
    private Integer ordinal;

    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JoinColumn(name = "text_id",nullable = false)
    @JsonBackReference
    private Text text;


    @ManyToMany(cascade = {CascadeType.PERSIST,
            CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "content_language",
            joinColumns = @JoinColumn(name = "content_id"),
            inverseJoinColumns = @JoinColumn(name = "language_id"))
    @Builder.Default
    @JsonManagedReference
    private Collection<Language> languages = new ArrayList<>();

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "script_id")
    private Script script;

//
//    @OneToMany(mappedBy = "content", cascade = CascadeType.ALL, orphanRemoval = true)
//    @Builder.Default
//    private Collection<Payload> payloads = new ArrayList<>();
}
