package com.saint.kris.service;

import com.saint.kris.dao.LanguageDao;
import com.saint.kris.entity.Example;
import com.saint.kris.entity.Language;
import com.saint.kris.model.WordModel;
import com.saint.kris.repository.LanguageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@RequiredArgsConstructor
public class DialectService extends WordFacade<Language, LanguageDao> {
    private final LanguageRepository repository;

    @Override
    public Optional<LanguageDao> fetch(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<LanguageDao> fetch(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Optional<Language> fetchEntity(Integer ordinal) {
        return Optional.empty();
    }

    @Override
    public Optional<Language> fetchEntity(UUID sku) {
        return Optional.empty();
    }

    @Override
    public Page<LanguageDao> fetchAll(Integer page, Integer size) {
        return null;
    }

    @Override
    public Collection<LanguageDao> fetchByWord(UUID sku) {
        return List.of();
    }

    @Override
    public Language update(Example example, int ordinal, int script, int language, int dialect, int rank, Integer root) {
        return null;
    }

    @Override
    public Language update(int ordinal, int rank, int wordOrdinal, int wordRank, int script, int language, int dialect) {
        return null;
    }

    @Override
    public Language add(Integer ordinal, Integer mediumOrdinal, Integer mediumRank) {
        return null;
    }

    @Override
    public Language fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect) {
        return null;
    }

    @Override
    public Language add(WordModel model) {
        return null;
    }
}
