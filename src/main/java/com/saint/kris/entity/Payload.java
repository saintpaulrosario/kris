package com.saint.kris.entity;


import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Table(name = "payload", uniqueConstraints = {
        @UniqueConstraint(name = "uc_payload_value", columnNames = {"value"})
})
@Entity
@Getter
@Setter
@SuperBuilder
@RequiredArgsConstructor
public class Payload extends BaseIdentifier {

    @Column(name = "value",nullable = false)
    private String value;

    @Column(name = "rank")
    private Integer rank;

    @ManyToMany(mappedBy = "payloads", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    private List<Sound> sounds = new ArrayList<>();

    @ManyToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(nullable = false)
    private Content content;

    @ManyToOne(cascade = {CascadeType.ALL})
    private Script script;





    @ManyToMany(mappedBy = "payloads", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @Builder.Default
    private List<Example> examples = new ArrayList<>();

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "dialect_id")
    private Dialect dialect;

}
