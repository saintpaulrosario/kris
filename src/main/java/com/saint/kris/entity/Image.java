package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;


@Entity
@Getter
@SuperBuilder
@NoArgsConstructor
@DiscriminatorValue("IMAGE")
public class Image extends Medium {

    @ManyToMany(mappedBy = "images", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    private Collection<Word> words = new ArrayList<>();

    @ManyToMany(mappedBy = "exampleImages", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    private Collection<Example> examples = new ArrayList<>();

}
