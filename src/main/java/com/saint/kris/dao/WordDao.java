package com.saint.kris.dao;

import com.saint.kris.entity.Type;
import com.saint.kris.model.Types;
import org.springframework.data.web.ProjectedPayload;

import java.util.Collection;
import java.util.List;

@ProjectedPayload
public interface WordDao extends IdentifierDao {
    Collection<IdentifierDao> getTexts();
    Collection<IdentifierDao> getContents();
    Collection<IdentifierDao> getImages();
    Collection<Types> getMaya();
    Collection<IdentifierDao> getExamples();
    //List<BaseIdentifierDao> getRoots();
}
