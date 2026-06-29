package com.saint.kris.repository;

import com.saint.kris.dao.WordDao;
import com.saint.kris.entity.Text;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.scheduling.annotation.Async;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.Future;

public interface TextRepository extends JpaRepository<Text, UUID> {

    List<Text> findAllByOrdinalIn(List<Integer> types);

    Optional<Text> findByOrdinal(Integer ordinal);

    Optional<Text> findByOrdinalAndWord_Ordinal(Integer row, Integer ordinal);
    Optional<Text> findByOrdinalAndScript_ordinal(Integer word, Integer script);

    //Optional<Text> findByOrdinalAndScript_Ordinal(Integer ordinal, Integer ordinal1);


    // Optional<Text> findByOrdinalAndTypes_Script_Ordinal(Integer ordinal, Integer ordinal1);

    //Optional<Text> findByOrdinalAndScriptOrdinal(Integer ordinal);
}
