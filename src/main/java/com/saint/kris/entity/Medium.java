package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "medium", indexes = {
        @Index(name = "idx_medium_ordinal_rank", columnList = "ordinal, rank")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uc_medium_check_sum", columnNames = {"check_sum"}),
        @UniqueConstraint(name = "uc_medium_ordinal_rank_type", columnNames = {"ordinal", "type", "rank"})
})
@SuperBuilder(builderMethodName = "mediumBuilder")
@RequiredArgsConstructor
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type",discriminatorType = DiscriminatorType.STRING)
@DiscriminatorValue("MEDIUM")
public abstract class Medium extends Identifier {
    @Lob
    @Column(name = "payload")

    //@Column(name = "payload")
    private byte[] payload;

    @Column(name = "rank")
    private Integer rank;

    @Column(name = "type", insertable=false, updatable=false)
    private String type;


    @Column(name = "size")
    private Long size;

    @Column(name = "check_sum",nullable = false,unique = true)
    private String checkSum;

    private Integer row;


    public String getPayloadAsString() {
        String encoding = Base64.getEncoder().encodeToString(this.payload);
        return encoding;
    }
}
