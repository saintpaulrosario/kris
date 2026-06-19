package com.saint.kris.service;

import com.saint.kris.entity.Type;
import com.saint.kris.entity.Word;
import com.saint.kris.repository.TypeRepository;
import com.saint.kris.repository.view.TypeViewRepository;
import com.saint.kris.web.request.TextRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TypeService {
    private final TypeRepository typeRepository;
    private final TypeViewRepository typeViewRepository;

    public List<Type> retrieveAll(){
        return null;
    }

    public Word getOrSave(TextRequest request) {
        var type = typeRepository.findByOrdinal(request.getOrdinal())
                .orElse(Type.builder()
                        .sku(UUID.randomUUID().toString())
                        .ordinal(request.getOrdinal())
                        .row(request.getRow())
                        .build());
        //type.getTexts().add(re)
        //return typeRepository.save(type);
        return null;
    }
}
