package com.saint.kris.converter;

import com.saint.kris.dao.PayloadDao;
import com.saint.kris.entity.Payload;
import com.saint.kris.service.PayloadFacade;
import com.saint.kris.web.request.Mapping;
import lombok.RequiredArgsConstructor;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
@RequiredArgsConstructor
public class NumericalConverter implements Converter<String, Integer> {
    private final PayloadFacade<Payload, PayloadDao> payloadFacade;

    public Map<String, Integer> convert(Mapping mapping){
        //String random =
        boolean isNumber = isNumber(mapping.getPairs().values());

        if(isNumber){
            Map<String,Integer> result = new HashMap<>();
            for (Map.Entry<String, String> entry : mapping.getPairs().entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                Integer conversion = convert(value);

                result.put(key, conversion);
            }
            return result;
        }else{
            return convert(mapping.getPairs(), mapping.getTargetScript(),mapping.isValueOrdinal());
        }

    }

    private Map<String,Integer> convert(Map<String,String> map, Integer targetScript,boolean ordinal){
        Map<String,Integer> result = new HashMap<>();

        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            String dbConversion;
            if(ordinal){
                dbConversion = fetchByScriptAndValue(targetScript,value);
            }else {
                dbConversion = fetchByScriptAndValue(targetScript,value);
            }
            Integer conversion = convert(dbConversion);
            result.put(key,conversion);
        }
        return result;
    }

    @Override
    public Integer convert(String source) {
        return Integer.parseInt(source);
    }

    @Override
    public <U> Converter<String, U> andThen(Converter<? super Integer, ? extends U> after) {
        return Converter.super.andThen(after);
    }

    private String fetchByScriptAndOrdinal(Integer script, Integer ordinal){
        Payload payload =  payloadFacade.fetchByScriptandOrdinal(script,ordinal).orElseThrow();
        return payload.getValue();
    }

    private String fetchByScriptAndValue(Integer script, String value){
       Payload payload =  payloadFacade.fetchByScriptAndValue(script,value).orElseThrow();
       return payload.getValue();
    }

//    private boolean isNumber(String value){
//        try {
//             Integer.parseInt(value);
//             return true;
//        } catch (NumberFormatException e) {
//            return false;
//        }
//    }

    private boolean isNumber(Collection<String> numbers){
        for(int i = 0 ; i < 10 ; i ++){
            String test = String.valueOf(i);
            if(!numbers.contains(test)){
                return false;
            }
        }
        return true;
    }
}
