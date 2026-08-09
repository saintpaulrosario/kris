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
@SuperBuilder
@RequiredArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class Medium extends Identifier {
    @Lob
    @Column(name = "payload",columnDefinition = "LONGBLOB")

    //@Column(name = "payload")
    private byte[] payload;

    @Column(name = "type", insertable=false, updatable=false)
    private String type;


    @Column(name = "size")
    private Long size;

    @Column(name = "check_sum",nullable = false,unique = true)
    private String checkSum;

    public String getPayloadAsString() {
        String encoding = Base64.getEncoder().encodeToString(this.payload);
        return encoding;
    }
}
