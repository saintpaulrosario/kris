package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;


@Table(name = "image", uniqueConstraints = {
        @UniqueConstraint(name = "uc_image_ordinal", columnNames = {"ordinal"})
})
@Entity
@Getter
@SuperBuilder
@NoArgsConstructor
public class Image extends Medium {

    @ManyToMany(mappedBy = "images", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    @JsonManagedReference
    private Collection<Translation> translations = new ArrayList<>();


//    @ManyToMany(mappedBy = "images", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
//    @JsonManagedReference
//    private Collection<Example> examples = new ArrayList<>();
//
//    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
//    @JoinTable(name = "image_translation",
//            joinColumns = @JoinColumn(name = "image_id"),
//            inverseJoinColumns = @JoinColumn(name = "translation_id"))
//    @Builder.Default
//    @JsonManagedReference
//    private Collection<Translation> translations = new ArrayList<>();
}
