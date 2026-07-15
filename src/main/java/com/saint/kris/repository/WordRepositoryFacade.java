//package com.saint.kris.repository;
//
//import com.saint.kris.dao.WordDao;
//import com.saint.kris.entity.Word;
//import com.saint.kris.model.Types;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//
//import java.util.Collection;
//import java.util.Optional;
//import java.util.UUID;
//
//public interface WordRepositoryFacade<W,D,T> extends JpaRepository<W,UUID>{
//    Optional<D> findProjectedBySkuAndType(UUID sku,String T);
//
//    Optional<D> findProjectedByOrdinalAndType(Integer ordinal,String T);
//
//    Collection<D> findAllProjectedByType(String T);
//    // use PagedModel
//    Page<D> findAllProjectedByType(
//            Pageable pageable,
//            String T
//    );
//
//    Optional<W> findBySkuAndType(UUID sku, String T);
//
//    @Query("select w from W w inner join w.types types where w.ordinal = ?1 and types in ?2")
//    Optional<W> findByOrdinalAndTypesIn(Integer ordinal, Collection<Types> types);
//
//    Optional<W> findByOrdinalAndType(Integer ordinal, String T);
//}
