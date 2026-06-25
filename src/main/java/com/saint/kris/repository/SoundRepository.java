package com.saint.kris.repository;

import com.saint.kris.entity.Sound;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SoundRepository extends JpaRepository<Sound, UUID> {
   // List<Sound> findAllByOrdinalAndDialect_ordinalIn(List<Integer> soundsOrdinals, Integer dialectOrdinals);

    List<Sound> findAllByOrdinalInAndDialects_OrdinalIn(Collection<Integer> ordinals, Collection<Integer> dialectOrdinals);

    Optional<Sound> findByOrdinal(Integer ordinal);
}
