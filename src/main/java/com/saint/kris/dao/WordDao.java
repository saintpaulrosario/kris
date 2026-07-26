package com.saint.kris.dao;

import com.saint.kris.entity.Type;
import com.saint.kris.model.Types;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.web.ProjectedPayload;

import java.util.Collection;
import java.util.List;

@ProjectedPayload
public interface WordDao extends IdentifierDao {
    Collection<IdentifierDao> getTexts();
    Collection<IdentifierDao> getContents();
    Collection<IdentifierDao> getImages();

    @Value("#{target.getMayaAsString()}")
    Collection<String> getMaya();
    Collection<IdentifierDao> getExamples();
    //List<BaseIdentifierDao> getRoots();
}
