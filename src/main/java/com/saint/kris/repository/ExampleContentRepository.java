package com.saint.kris.repository;

import com.saint.kris.entity.ExampleContent;
import com.saint.kris.entity.Text;
import com.saint.kris.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface ExampleContentRepository extends JpaRepository<ExampleContent, UUID> {
    Optional<ExampleContent>findByLanguageAndText(Word language, Text text);

    @Query("""
    select c from ExampleContent c where c.ordinal = ?1 and c.script.ordinal = ?2 and c.language.ordinal = ?3""")
    Optional<ExampleContent> findByOrdinalScriptLanguage(Integer ordinal, Integer script, Integer language);
}
