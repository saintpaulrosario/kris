package com.saint.kris.service;

import com.saint.kris.dao.*;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TranslationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class TranslationService extends WordFacade<Translation, TranslationDao> {
    private final TranslationRepository repository;
    private final BaseService services;
    private final ModelMapper modelMapper;


    @Override
    public Translation add(Integer ordinal, Integer script, Integer language, Integer dialect, String payload) {
        // validate langiage and dialect nullabiliy
        Translation entity = fetchEntity(ordinal).orElseGet(()-> repository.save(Translation.builder()
                .ordinal(ordinal).build()));

        services.getTranslationTextService().add(entity,script, language,dialect,payload);
        return entity;
    }

    @Override
    public Translation update(Integer ordinal1, Integer ordinal2) {
        return null;
    }

    @Override
    public Translation addImage(Integer ordinal, Integer imageOrdinal) {
        Translation translation = fetchEntity(ordinal).orElseThrow();
        Image image = services.getImageService().fetchEntity(imageOrdinal).orElseThrow();

        if(!translation.getImages().contains(image)){
            translation.getImages().add(image);
            translation = repository.save(translation);
        }

        return translation;
    }

    @Override
    public Page<TranslationDao> fetchAll(Integer page, Integer size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );
        return repository.findAllProjectedBy(pageable);
    }

    @Override
    public Optional<TranslationDao> fetch(Integer ordinal) {
        return repository.findProjectedByOrdinal(ordinal);
    }

    @Override
    public Optional<TranslationDao> fetch(UUID sku) {
        return repository.findProjectedBySku(sku);
    }


    @Override
    public Optional<Translation> fetchEntity(Integer ordinal) {
        return repository.findByOrdinal(ordinal);
    }

    @Override
    public Optional<Translation> fetchEntity(UUID sku) {
        return repository.findBySku(sku);
    }

    @Override
    public Page<Translation> fetchAll(
            Integer page,
            Integer size,
            Specification<Translation> specification
    ) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<Translation> translations =
                repository.findAll(specification, pageable);

        return translations;
    }

//    public Collection<DetailDao> fetchAll(Integer page, Integer size, List<UUID> scripts, List<UUID> languages, List<UUID> dialects) {
//
//        Pageable pageable = PageRequest.of(
//                page,
//                size,
//                Sort.by("createdDate").descending()
//        );
//
//        Page<IdentifierDao> dao = repository.getAllProjectedBy(pageable);
//        Collection<DetailDao> results = new ArrayList<>();
//        for(IdentifierDao identifier: dao.getContent()){
//            var detailDaoBuilder = DetailDao.builder().word(identifier);
//            //Example<Text> textExample = Example.of();
//            //Collection<IdentifierDao> textsDao = services.getTranslationTextService().findAllProjectedBy();
//            Collection<AttributeDao> attributesDao = new ArrayList<>();
//            for(UUID scriptId: scripts){
//               TranslationText text = TranslationText.builder()
//                       .word(Translation.builder()
//                               .sku(identifier.getSku())
//                               .build())
//
//                       .script(Script.builder()
//                               .sku(scriptId)
//                               .build())
//                       .build();
//
//               Collection<IdentifierDao> textDao = services.getTextService().findAllProjectedBy(Example.of(text));
//
//               for(IdentifierDao textId: textDao){
//                   for(UUID langId: languages){
//
//                       TranslationContent content = TranslationContent.builder().text(TranslationText.builder()
//                                       .sku(textId.getSku())
//                               .build()).build();
//
//                       Collection<IdentifierDao> contentDao = services.
//
//                   }
//               }
//
//            }
//           var detailDao =  detailDaoBuilder.attributes(attributesDao).build();
//            results.add(detailDao);
//        }
//        return results;
//    }
}
