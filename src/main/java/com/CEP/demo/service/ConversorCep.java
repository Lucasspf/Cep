package com.CEP.demo.service;

public interface ConversorCep  {
    <T> T obterCep(String json, Class<T> tClass);
}
