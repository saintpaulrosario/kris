package com.saint.kris.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WordModel {
   private WordMetadata word;
   private WordMetadata reference;
}
