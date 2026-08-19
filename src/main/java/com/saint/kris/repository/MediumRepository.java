package com.saint.kris.repository;

import com.saint.kris.dao.MediumDao;
import com.saint.kris.entity.Medium;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.UUID;

public interface MediumRepository extends JpaRepository<Medium, UUID> {

    boolean existsByCheckSum(String checkSum);


    Collection<MediumDao> findAllProjectedBy();

    Collection<MediumDao> findAllProjectedBySkuIn(Collection<UUID> identifiers);
}
