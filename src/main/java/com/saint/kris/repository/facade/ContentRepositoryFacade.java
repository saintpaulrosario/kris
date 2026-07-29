package com.saint.kris.repository.facade;

import com.saint.kris.dao.ContentDao;
import com.saint.kris.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface ContentRepositoryFacade<E extends Content,D extends ContentDao> extends JpaRepository<Content, UUID> {
    Optional<E> findBySkuAndType(UUID sku, String type);

    Optional<E> findByOrdinalAndType(Integer ordinal, String type);

    Optional<D> findProjectedBySkuAndType(UUID sku, String type);

    Optional<D> findProjectedByOrdinalAndType(Integer ordinal, String type);

    @Query("""
    select c
    from Content c
    join c.languages l
    where c.ordinal = ?1
      and c.script.ordinal = ?2
      and l.ordinal = ?3
      and c.type = ?4
    """)
    Optional<E> findByOrdinalScriptLanguageAndType(
            Integer ordinal,
            Integer script,
            Integer language,
            String type
    );
    @Query("""
            select c from Content c where c.ordinal = ?1 and c.script.ordinal = ?2  and c.type = ?3""")
    Optional<E> findByOrdinalScriptAndType(Integer ordinal, Integer script, String type);


//    @Select("""
//        SELECT c.*
//        FROM content c
//        JOIN script s
//            ON c.script_id = s.id
//        JOIN content_language cl
//            ON c.id = cl.content_id
//        JOIN language l
//            ON cl.language_id = l.id
//        WHERE c.ordinal = #{ordinal}
//          AND s.ordinal = #{script}
//          AND l.ordinal = #{language}
//          AND c.type = #{type}
//        """)
//    Optional<Content> findByOrdinalScriptLanguageAndType(
//            @Param("ordinal") Integer ordinal,
//            @Param("script") Integer script,
//            @Param("language") Integer language,
//            @Param("type") String type
//    );
}
