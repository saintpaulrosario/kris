package com.saint.kris.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.SuperBuilder;

@Table(name = "video")
@Entity
@Getter
@SuperBuilder
@RequiredArgsConstructor
public class Video extends Medium{
}
