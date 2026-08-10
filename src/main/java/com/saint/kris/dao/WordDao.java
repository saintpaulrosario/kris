package com.saint.kris.dao;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.saint.kris.dto.IdentifierDto;
import org.springframework.data.web.ProjectedPayload;

import java.util.Collection;

@ProjectedPayload
public interface WordDao extends IdentifierDao {
     Collection<IdentifierDao> getTexts();
     Collection<IdentifierDao> getImages();
}
