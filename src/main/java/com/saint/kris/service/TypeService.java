package com.saint.kris.service;

import com.saint.kris.entity.Element;
import com.saint.kris.repository.TypeRepository;
import com.saint.kris.repository.dao.TypeDaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TypeService {
    private final TypeRepository typeRepository;
    private final TypeDaoRepository typeDaoRepository;

    public List<Element> findEntitiesByOrdinal(List<Integer> typesOrdinals) {
        return typeRepository.findAllByOrdinalIn(typesOrdinals);
    }
}
