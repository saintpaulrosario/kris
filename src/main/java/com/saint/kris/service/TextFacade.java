package com.saint.kris.service;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.*;
import com.saint.kris.model.Types;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public abstract class TextFacade<W extends Instruction,E extends Text ,D extends TextDao> {

    //@Transactional
    public abstract E add(W word, Script script, String payload);
    public abstract Optional<D> fetch(Integer ordinal);
    public abstract Optional<D> fetch(UUID sku);
    public abstract Optional<E> fetchEntity(Integer ordinal);
    public abstract Optional<E> fetchEntity(UUID sku);
    public abstract Optional<E> fetchByOrdinalAndScript(Integer ordinal, Integer script);
    public  abstract Collection<D> fetchAll();
}
