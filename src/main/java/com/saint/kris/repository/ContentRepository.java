package com.saint.kris.repository;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import com.saint.kris.entity.Language;
import com.saint.kris.entity.Script;
import com.saint.kris.entity.Text;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.lang.NonNull;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ContentRepository extends JpaRepository<Content, UUID> {
    Optional<Content> findByOrdinal(Integer ordinal);

    @Query("""
            select c from Content c inner join c.language language
            where c.ordinal = ?1 and c.script.ordinal = ?2 and language.ordinal = ?3""")
    Optional<Content> findByOrdinalScriptLanguage(@NonNull Integer ordinal,
                                                              @NonNull Integer ordinal1, @NonNull Integer ordinal2);


    Optional<Content> findByScriptAndLanguageAndText(Script script, Language language, Text text);

    List<ContentDao> findProjectedByText_sku(UUID textIdentifier);

    Optional<ContentDao> findProjectedBySku(UUID sku);

    List<ContentDao> findAllProjectedBy();

    Optional<Content> findByText(Text text);

    Optional<Content> findByTextAndLanguage(Text text, Language language);
}
