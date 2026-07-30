package com.saint.kris.service;

import com.saint.kris.entity.Example;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import com.saint.kris.model.Types;
import com.saint.kris.model.WordModel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PagedModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;


@Getter
public abstract class WordFacade<E,D> {
    public abstract Optional<D> fetch(Integer ordinal);

    public abstract Optional<D> fetch(UUID sku);

    public abstract Optional<E> fetchEntity(Integer ordinal);

    public abstract Optional<E> fetchEntity(UUID sku);

    public abstract PagedModel<D> fetchAll(Integer page, Integer size);

    @Transactional
    public abstract E add(
            Integer ordinal,
            Integer script,
            String payload
    );
}
