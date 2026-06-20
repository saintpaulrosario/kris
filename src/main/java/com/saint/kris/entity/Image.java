package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Table(name = "image")
@Entity
@Getter
@Setter
@SuperBuilder
@RequiredArgsConstructor
public class Image extends BaseIdentity{

    @Lob
    @Column(name = "payload", columnDefinition = "LONGBLOB")
    private byte[] payload;

    private String contentType;

    private String fileName;

    private String description;

    private List<String> tags;

    private long size;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "image_words",
            joinColumns = @JoinColumn(name = "image_id"),
            inverseJoinColumns = @JoinColumn(name = "word_id"))
    private List<Word> words = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "image_sounds",
            joinColumns = @JoinColumn(name = "image_id"),
            inverseJoinColumns = @JoinColumn(name = "sound_id"))
    private List<Sound> sounds = new ArrayList<>();

}
