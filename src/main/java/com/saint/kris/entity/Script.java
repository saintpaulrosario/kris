package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "script", uniqueConstraints = {
        @UniqueConstraint(name = "uc_script_ordinal", columnNames = {"ordinal"})
})
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class Script extends Text{

    @OneToMany(mappedBy = "script", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Text> texts = new ArrayList<>();
}
