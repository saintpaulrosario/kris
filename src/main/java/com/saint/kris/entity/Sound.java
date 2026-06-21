package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Table(name = "sound")
@Entity
@Getter
@Setter
@SuperBuilder
@RequiredArgsConstructor
public class Sound extends BaseIdentity{

    @Lob
    @Column(name = "payload", columnDefinition = "LONGBLOB")
    private byte[] payload;

    private String contentType;

    private String fileName;

    private String description;

    @Builder.Default
    private List<String> tags = new ArrayList<>();

    private long size;

    @ManyToMany(cascade = {CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "sound_contents",
            joinColumns = @JoinColumn(name = "sound_id"),
            inverseJoinColumns = @JoinColumn(name = "content_id"))
    private List<Content> contents = new ArrayList<>();

    @ManyToMany(mappedBy = "sounds", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    private List<Image> images = new ArrayList<>();

}
