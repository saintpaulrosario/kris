package com.saint.kris.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "word")
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@SuperBuilder
@RequiredArgsConstructor
public class Word extends BaseIdentity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    @Builder.Default
    //@JsonManagedReference
    private List<Text> texts = new ArrayList<>();
}
