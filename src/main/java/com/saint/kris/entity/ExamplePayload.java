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
@Setter
@SuperBuilder
@NoArgsConstructor
@DiscriminatorValue("EXAMPLE")
public class ExamplePayload extends Payload {
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "example_payload_sound",
            joinColumns = @JoinColumn(name = "example_Payload_id"),
            inverseJoinColumns = @JoinColumn(name = "sound_id"))
    @Builder.Default
    private Collection<Sound> exampleSounds = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "payload_videos",
            joinColumns = @JoinColumn(name = "example_payload_id"),
            inverseJoinColumns = @JoinColumn(name = "video_id"))
    @Builder.Default
    private Collection<Video> videos = new ArrayList<>();

}
