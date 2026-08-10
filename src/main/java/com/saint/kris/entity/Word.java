package com.saint.kris.entity;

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
@Inheritance(strategy = InheritanceType.JOINED)
@SuperBuilder(builderMethodName = "wordBuilder")
@NoArgsConstructor
public class Word extends Identifier {

    @Column(name = "ordinal")
    @Positive
    @EqualsAndHashCode.Include
    private Integer ordinal;

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    @Builder.Default
    @JsonManagedReference
    private Collection<Text> texts = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "word_image",
            joinColumns = @JoinColumn(name = "word_id"),
            inverseJoinColumns = @JoinColumn(name = "image_id"))
    @Builder.Default
    private Collection<Image> images = new ArrayList<>();

}
