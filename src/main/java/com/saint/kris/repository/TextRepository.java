package com.saint.kris.repository;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.Future;

public interface TextRepository extends JpaRepository<Text, UUID> {

    List<Text> findAllByOrdinalIn(List<Integer> types);

    Optional<Text> findByOrdinal(Integer ordinal);

    Optional<Text> findByScript_ordinal(Integer script);


    Optional<Text> findByOrdinalAndScript_ordinal(Integer ordinal, Integer script);

    Optional<Text> findByOrdinalAndScript(Integer ordinal, Script script);

    Optional<Text> findByWord(Word word);

    Optional<TextDao> findProjectedByOrdinal(Integer ordinal);

    Collection<TextDao> findAllProjectedBy();

    Optional<TextDao> findProjectedBySku(UUID sku);

    Optional<Text> findByScriptAndWord(Script script, Word word);

    Optional<Text> findBySku(UUID sku);
}
