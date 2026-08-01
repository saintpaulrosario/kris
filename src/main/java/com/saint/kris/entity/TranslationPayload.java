package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Collection;


@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@Entity
@Table(name = "word_payload")
public class TranslationPayload extends Payload {

    @ManyToOne(cascade = {CascadeType.ALL},fetch = FetchType.LAZY)
    private TranslationContent root;

    @OneToMany(mappedBy = "payload", cascade = CascadeType.ALL, orphanRemoval = true)
    private Collection<TranslationTrait> traits = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "payload_content",
            joinColumns = @JoinColumn(name = "payload_id"),
            inverseJoinColumns = @JoinColumn(name = "content_id"))
    @Builder.Default
    private Collection<TranslationContent> contents = new ArrayList<>();

}
