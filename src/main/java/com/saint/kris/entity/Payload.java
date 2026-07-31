package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;


@Getter
@Setter
@Entity
@Table(uniqueConstraints = {
        @UniqueConstraint(name = "uc_payload_value", columnNames = {"value"})
})
@SuperBuilder
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class Payload extends Identifier {
    @Column(name = "value", nullable = false)
    private String value;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "payload_dialects",
            joinColumns = @JoinColumn(name = "payload_id"),
            inverseJoinColumns = @JoinColumn(name = "word_id"))
    @Builder.Default
    private Collection<Dialect> dialects = new ArrayList<>();



    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.REFRESH, CascadeType.DETACH},fetch = FetchType.LAZY)
    @JoinTable(name = "payload_sounds",
            joinColumns = @JoinColumn(name = "payload_id"),
            inverseJoinColumns = @JoinColumn(name = "sound_id"))
    @Builder.Default
    private Collection<Sound> sounds = new ArrayList<>();

}
