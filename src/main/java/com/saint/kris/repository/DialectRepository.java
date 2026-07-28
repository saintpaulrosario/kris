package com.saint.kris.repository;

import com.saint.kris.entity.Dialect;
import com.saint.kris.entity.Script;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DialectRepository extends JpaRepository<Dialect, Script> {
}
