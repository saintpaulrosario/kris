package com.saint.kris.dao;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.saint.kris.entity.Image;
import org.springframework.beans.factory.annotation.Value;

import java.util.Collection;

public interface ExampleDao extends WordDao{
    Collection<IdentifierDao> getWords();
    Collection<IdentifierDao> getVideos();
    Collection<IdentifierDao> getPayloads();
}
