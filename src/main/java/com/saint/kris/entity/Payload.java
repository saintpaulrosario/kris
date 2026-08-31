package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;


@Getter
@Setter
@Entity
@Table(name = "Payload", uniqueConstraints = {
        @UniqueConstraint(name = "uc_payload_content_id_value", columnNames = {"content_id", "checksum"})
})
@SuperBuilder
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class Payload extends Identifier {
    @Column(name = "value", nullable = false)
    private String value;

    @Column(name = "checkSum", nullable = false)
    private String checkSum;

    @ManyToOne(cascade = CascadeType.ALL, optional = false,fetch = FetchType.LAZY)
    @JoinColumn(name = "content_id", nullable = false)
    @JsonBackReference
    private Content content;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "payload_dialect",
            joinColumns = @JoinColumn(name = "payload_id"),
            inverseJoinColumns = @JoinColumn(name = "word_id"))
    @Builder.Default
    @JsonBackReference
    private Collection<Dialect> dialects = new ArrayList<>();

    @OneToMany(mappedBy = "payload", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    @JsonManagedReference
    @Builder.Default
    private Collection<Trait> traits = new ArrayList<>();

    @Column(name = "row",nullable = false)
    @ElementCollection
    @Builder.Default
    private Set<Integer> rows = new HashSet<>();

    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JoinColumn(name = "language_id")
    @JsonBackReference
    private Language language;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "Payload_types",
            joinColumns = @JoinColumn(name = "payload_id"),
            inverseJoinColumns = @JoinColumn(name = "type_id"))
    @Builder.Default
    @JsonBackReference
    private Collection<Type> types = new ArrayList<>();
}
