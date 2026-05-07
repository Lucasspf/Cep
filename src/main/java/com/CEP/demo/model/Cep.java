package com.CEP.demo.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Cep( String cep, String logradouro, String localidade, String complemento, String bairro, Boolean erro) {
    @Override
    public String toString() {
        return String.format( "Rua: %s, Bairro: %s, Cidade: %s",
                logradouro, bairro, localidade);
    }
}
