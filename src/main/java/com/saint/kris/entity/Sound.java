package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Table(name = "sound", indexes = {
        @Index(name = "idx_sound_id_sku_ordinal", columnList = "id, sku, ordinal, check_sum")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uc_sound_ordinal_check_sum", columnNames = {"ordinal", "check_sum"}),
        @UniqueConstraint(name = "uc_sound_sku_check_sum", columnNames = {"sku", "check_sum"})
})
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
