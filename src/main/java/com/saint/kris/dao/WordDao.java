package com.saint.kris.dao;

import com.saint.kris.model.Types;
import org.springframework.data.web.ProjectedPayload;

import java.util.Collection;

@ProjectedPayload
public interface WordDao extends InstructionDao {
    Collection<IdentifierDao> getTexts();
    Collection<IdentifierDao> getExamples();
}
