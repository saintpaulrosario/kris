package com.saint.kris.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "type")
@SuperBuilder
@Getter
@Setter
@NoArgsConstructor
public class Type extends Word {

    @ManyToMany(mappedBy = "types", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    private List<Text> texts = new ArrayList<>();

    @ManyToMany(mappedBy = "types", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    private List<Content> contents = new ArrayList<>();

}
