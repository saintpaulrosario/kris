package com.saint.kris.service;

import com.saint.kris.entity.Language;
import com.saint.kris.repository.LanguageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class LanguageService {
    private final LanguageRepository languageRepository;
    public Optional<Language> findByOrdinal(Integer ordinal) {
        return languageRepository.findByOrdinal(ordinal);
    }
}
