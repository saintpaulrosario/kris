package com.saint.kris.repository;

import com.saint.kris.entity.ExampleContent;
import com.saint.kris.entity.Language;
import com.saint.kris.entity.Text;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface ExampleContentRepository extends JpaRepository<ExampleContent, UUID> {
    Optional<ExampleContent>findByLanguageAndText(Language language, Text text);

    @Query("""
            select c from Content c inner join c.language language
            where c.ordinal = ?1 and c.script.ordinal = ?2 and language.ordinal = ?3""")
    ExampleContent findByOrdinalScriptLanguage(Integer ordinal, Integer script, Integer language);
}
