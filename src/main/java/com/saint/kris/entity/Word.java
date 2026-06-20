package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "word", uniqueConstraints = {
        @UniqueConstraint(name = "uc_word_sku", columnNames = {"sku"})
})
@Getter
@Setter
@SuperBuilder
@RequiredArgsConstructor
//@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Word extends BaseIdentity {
    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Text> texts = new ArrayList<>();

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Content> contents = new ArrayList<>();

    @ManyToMany(mappedBy = "words", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    private List<Image> images = new ArrayList<>();

}
