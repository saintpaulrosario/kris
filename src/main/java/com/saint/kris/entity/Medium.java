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
@Table(name = "medium", uniqueConstraints = {
        @UniqueConstraint(name = "uc_medium_ordinal_rank", columnNames = {"ordinal", "rank", "check_sum"}),
        @UniqueConstraint(name = "uc_medium_check_sum", columnNames = {"check_sum"}),
        @UniqueConstraint(name = "uc_medium_ordinal_type", columnNames = {"ordinal", "type"})
})
@SuperBuilder
@RequiredArgsConstructor
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type",discriminatorType = DiscriminatorType.STRING)
@DiscriminatorValue("MEDIUM")

public class Medium extends Identifier {

    @Column(name = "payload", columnDefinition = "LONGBLOB")

    //@Column(name = "payload")
    private byte[] payload;


    @Column(name = "file_name")
    private String fileName;

    private String description;

    @Column(name = "rank")
    private Integer rank;

    @Column(name = "type", insertable=false, updatable=false)
    private String type;

//    @ElementCollection
//    @Builder.Default
//    @Column(name = "tags")
//    private List<String> tags = new ArrayList<>();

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
