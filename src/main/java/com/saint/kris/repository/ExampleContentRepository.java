package com.saint.kris.repository;

import com.saint.kris.dao.ExampleContentDao;
import com.saint.kris.entity.ExampleContent;
import com.saint.kris.repository.facade.ContentRepositoryFacade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface ExampleContentRepository extends ContentRepositoryFacade<ExampleContent, ExampleContentDao> {

}
