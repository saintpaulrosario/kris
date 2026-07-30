package com.saint.kris.converter;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.WordContent;
import com.saint.kris.entity.WordPayload;
import com.saint.kris.entity.Word;
import com.saint.kris.entity.WordText;
import com.saint.kris.service.PayloadFacade;
import com.saint.kris.service.WordPayloadService;
import com.saint.kris.web.request.Converter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
@RequiredArgsConstructor
public class NumericalConverter implements org.springframework.core.convert.converter.Converter<String, Integer> {
    //private final PayloadFacade<Word, WordText, WordContent, WordPayload, PayloadDao> payloadFacade;
    private WordPayloadService payloadService;

    public Map<String, Integer> convert(Converter converter) {

        boolean isNumber = isNumber(converter.getPairs().values());

        if (isNumber) {

            Map<String, Integer> result = new HashMap<>();

            for (Map.Entry<String, String> entry : converter.getPairs().entrySet()) {
                Integer conversion = convert(entry.getValue());
                result.put(entry.getKey(), conversion);
            }

            return result;

        } else {
            return convert(
                    converter.getPairs(),
                    converter.getTargetScript(),
                    converter.isValueOrdinal()
            );
        }
    }

    private Map<String, Integer> convert(
            Map<String, String> map,
            Integer targetScript,
            boolean ordinal
    ) {
        Map<String, Integer> result = new HashMap<>();

        for (Map.Entry<String, String> entry : map.entrySet()) {
            String conversion;
            if (ordinal) {
                Integer parseInt = convert(entry.getValue());
                conversion = fetchByScriptAndOrdinal(targetScript, parseInt);
            } else {
                conversion = fetchByScriptAndValue(targetScript, entry.getValue());
            }
            Integer intVal = convert(conversion);
            result.put(entry.getKey(), intVal);
        }

        return result;
    }

    @Override
    public Integer convert(String source) {
        return Integer.parseInt(source);
    }

    @Override
    public <U> org.springframework.core.convert.converter.Converter<String, U> andThen(org.springframework.core.convert.converter.Converter<? super Integer, ? extends U> after) {
        return org.springframework.core.convert.converter.Converter.super.andThen(after);
    }

    private String fetchByScriptAndOrdinal(Integer script, Integer ordinal){
        WordPayload wordPayload =  payloadService.fetchByOrdinalAndScript(ordinal,script).orElseThrow();
        return wordPayload.getValue();
    }

    private String fetchByScriptAndValue(Integer script, String value){
      // Payload payload =  payloadFacade.fetchByScriptAndValue(script,value).orElseThrow();
       //return payload.getValue();
        return null;
    }

    private boolean isNumber(Collection<String> numbers){
        for(int i = 1 ; i < 10 ; i ++){
            String test = String.valueOf(i);
            if(!numbers.contains(test)){
                return false;
            }
        }
        return true;
    }
}
