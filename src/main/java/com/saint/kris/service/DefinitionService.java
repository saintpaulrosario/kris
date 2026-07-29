//package com.saint.kris.service;
//
//import com.saint.kris.dao.DefinitionDao;
//import com.saint.kris.dao.DefinitionTextDao;
//import com.saint.kris.entity.Definition;
//import com.saint.kris.entity.Example;
//import com.saint.kris.entity.Word;
//import com.saint.kris.model.Types;
//import com.saint.kris.model.WordModel;
//import com.saint.kris.repository.DefinitionRepository;
//import org.springframework.data.domain.Page;
//import org.springframework.stereotype.Service;
//
//import java.util.Collection;
//import java.util.List;
//import java.util.Optional;
//import java.util.UUID;
//
//@Service
//public class DefinitionService extends  WordFacade<Definition, DefinitionDao> {
//    private final DefinitionRepository repository;
//    private final TextFacade<Definition,DefinitionText, DefinitionTextDao> textFacade;
//    public DefinitionService(BaseService services, DefinitionRepository repository, TextFacade<Definition, DefinitionText, DefinitionTextDao> textFacade) {
//        super(services);
//        this.repository = repository;
//        this.textFacade = textFacade;
//    }
//
//    @Override
//    public Definition add(WordModel model) {
//        Word word = getServices().getWordService().fetchEntity(model.getOrdinal()).orElseThrow();
//        Word scriptEntity = getServices().getWordService().fetchEntity(model.getScript()).orElseThrow();
//        Word languageEntity = getServices().getWordService().fetchEntity(model.getLanguage()).orElseThrow();
//        Word dialectEntity = getServices().getWordService().fetchEntity(model.getDialect()).orElseThrow();
//        Definition definition = fetchEntity(model.getOrdinal())
//                .orElseGet(()-> repository.save(Definition.builder()
//                        .ordinal(model.getOrdinal())
//                        .word(word)
//                        .build()));
//
//
//        textFacade.add(definition,scriptEntity,languageEntity,dialectEntity, model.getRow(), model.getText(), model.getRank(), null);
//
//        return definition ;
//    }
//
//    @Override
//    public Optional<DefinitionDao> fetch(Integer ordinal) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Optional<DefinitionDao> fetch(UUID sku) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Collection<DefinitionDao> fetchAll() {
//        return List.of();
//    }
//
//    @Override
//    public Page<DefinitionDao> fetchAllByMaya(Types maya, Integer page, Integer size) {
//        return null;
//    }
//
//    @Override
//    public Optional<Definition> fetchEntity(Integer ordinal) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Optional<Definition> fetchEntity(UUID sku) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Page<DefinitionDao> fetchAll(Integer page, Integer size) {
//        return null;
//    }
//
//    @Override
//    public Collection<DefinitionDao> fetchByWord(UUID sku) {
//        return List.of();
//    }
//
//    @Override
//    public Definition update(Example example, int ordinal, int script, int language, int dialect, int rank, Integer root) {
//        return null;
//    }
//
//    @Override
//    public Definition update(int ordinal, int rank, int wordOrdinal, int wordRank, int script, int language, int dialect) {
//        return null;
//    }
//
//    @Override
//    public Definition add(Integer ordinal, Integer mediumOrdinal, Integer mediumRank) {
//        return null;
//    }
//
//    @Override
//    public Definition fetchByOrdinalRankAndDialect(Integer ordinal, Integer rank, Integer dialect) {
//        return null;
//    }
//
//}
