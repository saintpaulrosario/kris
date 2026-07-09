package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Table(name = "image", indexes = {
        @Index(name = "idx_image_id_sku_ordinal", columnList = "id, sku, ordinal, check_sum")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uc_image_ordinal_check_sum", columnNames = {"ordinal", "check_sum"}),
        @UniqueConstraint(name = "uc_image_sku_check_sum", columnNames = {"sku", "check_sum"})
})
@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@DiscriminatorValue("IMAGE")
public class Image extends Instrument{
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinTable(name = "image_words",
            joinColumns = @JoinColumn(name = "image_id"),
            inverseJoinColumns = @JoinColumn(name = "word_id"))
    @Builder.Default
    private List<Word> words = new ArrayList<>();
}
