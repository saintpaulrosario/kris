package com.saint.kris.service;

import com.saint.kris.dao.*;
import com.saint.kris.dto.AttributeDto;
import com.saint.kris.dto.DetailDto;
import com.saint.kris.dto.IdentifierDto;
import com.saint.kris.dto.TranslationDto;
import com.saint.kris.entity.*;
import com.saint.kris.repository.TranslationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class TranslationService extends WordFacade<Translation, TranslationDao> {
    private final TranslationRepository repository;
    private final BaseService services;


    @Override
    public Translation add(Integer ordinal, Integer script, String payload) {
        Translation entity = fetchEntity(ordinal).orElseGet(()-> repository.save(Translation.builder()
                .ordinal(ordinal).build()));

        services.getTranslationTextService().add(entity,script,payload);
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
    public Page<IdentifierDao> getAllProjectedBy(Pageable pageable) {
        return repository.getAllProjectedBy(pageable);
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
    public Page<TranslationDao> fetchAll(Integer page, Integer size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        Page<TranslationDao> result = repository.findAllProjectedBy(pageable);
        return result;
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
