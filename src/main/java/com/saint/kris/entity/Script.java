package com.saint.kris.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;

@Table(name = "script", uniqueConstraints = {
        @UniqueConstraint(name = "uc_script_ordinal", columnNames = {"ordinal"})
})
@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class Script extends Word {

    @ManyToMany(mappedBy = "scripts", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    private Collection<Language> languages = new ArrayList<>();

    @Override
    public void setOrdinal(Integer ordinal) {
        super.setOrdinal(ordinal);
    }
}