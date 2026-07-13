package com.saint.kris.converter;

import com.saint.kris.model.Types;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class TypesConverter implements Converter<String, Types> {


    @Override
    public Types convert(String source) {
        return Types.fromValue(source);
    }
}