package com.saint.kris.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.apache.tika.Tika;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

@Getter
@Setter
@SuperBuilder
@MappedSuperclass
@RequiredArgsConstructor
@DiscriminatorColumn(name = "type")
public class Instrument extends BaseIdentifier {
    @Lob
    @Column(name = "payload", columnDefinition = "LONGBLOB")
    private byte[] payload;

    private String contentType;

    private String fileName;

    private String description;

    @Builder.Default
    private List<String> tags = new ArrayList<>();

    private long size;

    private long duration;

    @Column(name = "check_sum",nullable = false,unique = true)
    private String checkSum;



    public String getPayloadAsString() {
        String encoding = Base64.getEncoder().encodeToString(this.payload);
        return encoding;
    }
}
