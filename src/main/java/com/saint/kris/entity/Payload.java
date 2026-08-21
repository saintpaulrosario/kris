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
@Table(name = "Payload", uniqueConstraints = {
        @UniqueConstraint(name = "uc_payload_content_id_value", columnNames = {"content_id", "value"})
})
@SuperBuilder
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public  class Payload extends Identifier {
    @Column(name = "value", nullable = false)
    private String value;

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
    @JsonManagedReference
    private Collection<Dialect> dialects = new ArrayList<>();


    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "payload_sounds",
            joinColumns = @JoinColumn(name = "payload_id"),
            inverseJoinColumns = @JoinColumn(name = "sound_id"))
    @Builder.Default
    @JsonManagedReference
    private Collection<Sound> sounds = new ArrayList<>();


    @OneToMany(mappedBy = "payload", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private Collection<Trait> traits = new ArrayList<>();

}
