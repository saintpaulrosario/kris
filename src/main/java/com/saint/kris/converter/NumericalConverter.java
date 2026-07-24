package com.saint.kris.converter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.core.convert.converter.GenericConverter;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class NumericalConverter implements Converter<String, Integer> {
    private final Map<String,Integer> nkoToLatinConverter;

    public NumericalConverter() {
        Map<String,Integer> nkoToLatin = new HashMap<>();
        nkoToLatin.put("߀",0);
        nkoToLatin.put("߁",1);
        nkoToLatin.put("߂",2);
        nkoToLatin.put("߃",3);
        nkoToLatin.put("߄",4);
        nkoToLatin.put("߅",5);
        nkoToLatin.put("߆",6);
        nkoToLatin.put("߇",7);
        nkoToLatin.put("߈",8);
        nkoToLatin.put("߉",9);
        this.nkoToLatinConverter = nkoToLatin;
    }

    @Override
    public Integer convert(String source) {
        return 0;
    }

    @Override
    public <U> Converter<String, U> andThen(Converter<? super Integer, ? extends U> after) {
        return Converter.super.andThen(after);
    }
}
