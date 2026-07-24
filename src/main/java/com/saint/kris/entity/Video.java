package com.saint.kris.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Entity
@Getter
@Setter
@SuperBuilder
@RequiredArgsConstructor
@DiscriminatorValue("VIDEO")
public class Video extends Medium{
    @ManyToMany(mappedBy = "videos", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    private Collection<Example> examples = new ArrayList<>();

    @ManyToMany(mappedBy = "videos", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    private Collection<ExamplePayload> examplePayloads = new ArrayList<>();

}
