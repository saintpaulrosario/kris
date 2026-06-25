package com.saint.kris.service;

import com.saint.kris.entity.*;
import com.saint.kris.repository.PayloadRepository;
import com.saint.kris.repository.dao.PayloadDaoRepository;
import com.saint.kris.web.request.ContentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PayloadService {
    private final PayloadRepository payloadRepository;
    private final PayloadDaoRepository payloadDaoRepository;
    private final ScriptService scriptService;
    private final DialectService dialectService;

    // todo should we check by the rank?
    @Transactional
    public Payload save(Content content, ContentRequest request) {
        try {
            boolean  payloadExist = payloadRepository.existsByOrdinalAndRankAndScript_Ordinal(content.getOrdinal(),request.getRank(),request.getScript());
            if(ObjectUtils.isEmpty(payloadExist)){
                throw new RuntimeException("payload already exist" + request.getPayload());
            }
            Script script = scriptService.findByOrdinal(request.getScript()).orElse(null);
            Dialect dialect = dialectService.findByOrdinal(request.getDialect()).orElse(null);

            Payload payload = Payload.builder()
                     .sku(UUID.randomUUID())
                     .ordinal(request.getOrdinal())
                     .rank(request.getRank())
                    .value(request.getPayload().trim())
                    .content(content)
                    .script(script)
                    .dialect(dialect)
                     .build();

            return payloadRepository.save(payload);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}
