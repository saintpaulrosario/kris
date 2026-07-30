package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;


@Table(name = "Text",uniqueConstraints = {
        @UniqueConstraint(name = "uc_text_script_word", columnNames = {"script_id", "word_id"}),
        @UniqueConstraint(name = "uc_text_ordinal_script_type", columnNames = {"ordinal", "script_id","type"})
})
@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Text extends Identifier {
    @ManyToOne(cascade = CascadeType.ALL, optional = false,fetch = FetchType.LAZY)
    @JoinColumn(name = "script_id", nullable = false)
    private Script script;
}
