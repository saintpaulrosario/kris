package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.SQLRestriction;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@SuperBuilder
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
//@SQLRestriction("EXISTS (SELECT 1 FROM language l WHERE l.content_id = id)")
public class Content extends Identifier {

    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JoinColumn(name = "text_id",nullable = false)
    @JsonBackReference
    private Text text;

    @Column(name = "ordinal",nullable = false)
    @Positive
    @EqualsAndHashCode.Include
    private Integer ordinal;

    @ManyToMany(cascade = {CascadeType.PERSIST,
            CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "content_language",
            joinColumns = @JoinColumn(name = "content_id"),
            inverseJoinColumns = @JoinColumn(name = "language_id"))
    @Builder.Default
    @JsonBackReference
    private Collection<Language> languages = new ArrayList<>();

    @OneToMany(mappedBy = "content", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    @Builder.Default
    @JsonManagedReference
    private Collection<Payload> payloads = new ArrayList<>();

    @Column(name = "row",nullable = false)
    @ElementCollection
    @Builder.Default
    private Set<Integer> rows = new HashSet<>();
}
