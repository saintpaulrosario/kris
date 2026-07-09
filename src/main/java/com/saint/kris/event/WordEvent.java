package com.saint.kris.event;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Word;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.Collection;
import java.util.List;


@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class WordEvent extends BaseEvent<Collection<WordDao>,Object> {
    private WordEventType type;
    private Collection<WordDao> payloads;
}
