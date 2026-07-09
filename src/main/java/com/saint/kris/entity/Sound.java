package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Table(name = "sound")
@Entity
@Getter
@Setter
@SuperBuilder
@RequiredArgsConstructor
@DiscriminatorValue("SOUND")
public class Sound extends Instrument {
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "sound_payload",
            joinColumns = @JoinColumn(name = "sound_id"),
            inverseJoinColumns = @JoinColumn(name = "payload_id"))
    @Builder.Default
    private Collection<Payload> payloads = new ArrayList<>();

}
