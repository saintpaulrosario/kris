package com.saint.kris.event;

import com.saint.kris.dao.TranslationDao;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.Collection;


@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class WordEvent extends BaseEvent<Collection<TranslationDao>,Object> {
    private WordEventType type;
    private Collection<TranslationDao> payloads;
}
