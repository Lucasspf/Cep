package com.CEP.demo.util;

import com.CEP.demo.service.ConversorCep;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class ConversorDados implements ConversorCep {

    private ObjectMapper  mapper = new ObjectMapper();

    @Override
    public <T> T obterCep(String json, Class<T> tClass) {
       try {
           return mapper.readValue(json, tClass);
       }catch (Exception e) {
           e.printStackTrace();
           return null;
       }

    }
}
