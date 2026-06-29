package com.saint.kris.repository;

import com.saint.kris.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;
import java.util.UUID;

public interface ContentRepository extends JpaRepository<Content, UUID> {
    Optional<Content> findByOrdinal(Integer ordinal);

    Optional<Content> findByOrdinalAndPayload(Integer ordinal, String payload);


    Optional<Content> findByOrdinalAndPayloadAndLanguages_OrdinalIs(Integer ordinal, String payload, int languageOrdinal);     // Optional<Content> findByRowAndOrdinal(Integer row,Integer ordinal);

    Optional<Content> findByOrdinalAndScript_OrdinalAndDialects_OrdinalAndLanguages_Ordinal(Integer ordinal, Integer ordinal1, Integer ordinal2, Integer ordinal3);

    Optional<Content> findByOrdinalAndText_OrdinalAndScript_Ordinal(Integer ordinal, Integer ordinal1,Integer ordinal2);

    Optional<Content> findByOrdinalAndText_Ordinal(Integer ordinal, Integer ordinal1);

    Optional<Content> findByOrdinalAndPayloadAndPlaceHolder(Integer ordinal, String payload, Boolean placeHolder);


    Optional<Content> findByOrdinalAndPlaceHolderAndScript_OrdinalAndDialects_OrdinalAndLanguages_Ordinal(Integer ordinal, boolean b,Integer ordinal1, Integer ordinal2, Integer ordinal3);
}
