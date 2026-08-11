package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;

@Entity
@Table(name = "translation_Text")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class TranslationText extends Text {

//    @OneToMany(mappedBy = "text", cascade = CascadeType.ALL,
//            orphanRemoval = true,fetch = FetchType.LAZY)
//    @Builder.Default
//    @JsonManagedReference
//    private Collection<TranslationContent> contents = new ArrayList<>();
}
